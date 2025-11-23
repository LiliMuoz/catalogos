package com.codeup.catalogo.infraestructura.excepcion;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manejador global de excepciones de infraestructura.
 * Convierte excepciones de dominio a respuestas HTTP.
 * Orden bajo para que otros handlers (como Swagger) tengan prioridad.
 */
@ControllerAdvice
@Order(org.springframework.core.Ordered.LOWEST_PRECEDENCE)
public class GlobalExceptionHandler {
    
    // Excluir completamente los endpoints de Swagger
    private boolean isSwaggerPath(String path) {
        if (path == null) return false;
        String lowerPath = path.toLowerCase();
        return lowerPath.startsWith("/v3/api-docs") || 
               lowerPath.startsWith("/swagger-ui") || 
               lowerPath.startsWith("/swagger-resources") ||
               lowerPath.contains("swagger") ||
               lowerPath.contains("api-docs");
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleResponseStatusException(
            ResponseStatusException ex,
            HttpServletRequest request) {
        
        // Excluir rutas de Swagger
        if (isSwaggerPath(request.getRequestURI())) {
            throw ex;
        }
        
        ErrorResponse errorResponse = new ErrorResponse(
                ex.getStatusCode().value(),
                ex.getStatusCode().toString(),
                ex.getReason()
        );
        errorResponse.setPath(request.getRequestURI());
        
        return ResponseEntity.status(ex.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {
        
        // Excluir rutas de Swagger - envolver y re-lanzar
        if (isSwaggerPath(request.getRequestURI())) {
            throw new RuntimeException(ex);
        }
        
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                "Error de validación en los datos enviados"
        );
        errorResponse.setPath(request.getRequestURI());

        List<ErrorResponse.ValidationError> validationErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new ErrorResponse.ValidationError(
                        error.getField(),
                        error.getDefaultMessage()
                ))
                .collect(Collectors.toList());

        errorResponse.setValidationErrors(validationErrors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    
    @ExceptionHandler(DominioExcepcion.class)
    public ResponseEntity<ErrorResponse> handleDominioExcepcion(
            DominioExcepcion ex,
            HttpServletRequest request) {
        
        HttpStatus status = switch (ex.getCodigo()) {
            case "NOT_FOUND" -> HttpStatus.NOT_FOUND;
            case "VALIDACION_ERROR" -> HttpStatus.BAD_REQUEST;
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
        
        ErrorResponse errorResponse = new ErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );
        errorResponse.setPath(request.getRequestURI());
        
        return ResponseEntity.status(status).body(errorResponse);
    }
    
    /**
     * Handler específico para NoResourceFoundException.
     * No procesa estas excepciones para evitar interferir con Swagger.
     * Retorna null para indicar que no procesó la excepción.
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoResourceFoundException(
            NoResourceFoundException ex,
            HttpServletRequest request) {
        // No procesar excepciones de recursos estáticos (Swagger, etc.)
        // Retornar null para que Spring maneje la excepción normalmente
        return null;
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            HttpServletRequest request) {
        
        String path = request.getRequestURI();
        
        // Excluir completamente excepciones de Swagger
        if (isSwaggerPath(path)) {
            // No procesar, dejar que Spring maneje normalmente
            return null;
        }
        
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "Ha ocurrido un error interno en el servidor"
        );
        errorResponse.setPath(path);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}

