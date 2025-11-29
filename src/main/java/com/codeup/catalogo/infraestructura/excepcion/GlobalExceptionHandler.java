package com.codeup.catalogo.infraestructura.excepcion;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.net.URI;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Manejador global de excepciones que estandariza las respuestas de error
 * usando ProblemDetail (RFC 7807).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    /**
     * Obtiene el traceId del MDC o genera uno nuevo.
     */
    private String getTraceId() {
        String traceId = MDC.get("traceId");
        if (traceId == null || traceId.isEmpty()) {
            traceId = UUID.randomUUID().toString();
        }
        return traceId;
    }
    
    /**
     * Maneja errores de validación (Bean Validation).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidationErrors(
            MethodArgumentNotValidException ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.warn("Error de validación - traceId: {}", traceId, ex);
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/validation"));
        problemDetail.setTitle("Error de Validación");
        problemDetail.setDetail("Los datos proporcionados no son válidos");
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        
        // Agregar detalles de los campos con error
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        problemDetail.setProperty("errors", errors);
        
        return ResponseEntity.badRequest().body(problemDetail);
    }
    
    /**
     * Maneja excepciones del dominio.
     */
    @ExceptionHandler(DominioExcepcion.class)
    public ResponseEntity<ProblemDetail> handleDominioException(
            DominioExcepcion ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.error("Excepción de dominio - traceId: {}, código: {}", traceId, ex.getCodigo(), ex);
        
        HttpStatus status = determineHttpStatus(ex.getCodigo());
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(status);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/domain"));
        problemDetail.setTitle("Error de Dominio");
        problemDetail.setDetail(ex.getMessage());
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        problemDetail.setProperty("codigo", ex.getCodigo());
        
        return ResponseEntity.status(status).body(problemDetail);
    }
    
    /**
     * Maneja errores de integridad de datos (violaciones de constraints).
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> handleDataIntegrityViolation(
            DataIntegrityViolationException ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.error("Violación de integridad de datos - traceId: {}", traceId, ex);
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.CONFLICT);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/data-integrity"));
        problemDetail.setTitle("Error de Integridad de Datos");
        problemDetail.setDetail("Los datos proporcionados violan las restricciones de la base de datos");
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problemDetail);
    }
    
    /**
     * Maneja entidades no encontradas.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleEntityNotFound(
            EntityNotFoundException ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.warn("Entidad no encontrada - traceId: {}", traceId, ex);
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/not-found"));
        problemDetail.setTitle("Recurso No Encontrado");
        problemDetail.setDetail(ex.getMessage());
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail);
    }
    
    /**
     * Maneja errores de autenticación.
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ProblemDetail> handleBadCredentials(
            BadCredentialsException ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.warn("Credenciales inválidas - traceId: {}", traceId);
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.UNAUTHORIZED);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/authentication"));
        problemDetail.setTitle("Error de Autenticación");
        problemDetail.setDetail("Credenciales inválidas");
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problemDetail);
    }
    
    /**
     * Maneja errores de autorización.
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ProblemDetail> handleAccessDenied(
            AccessDeniedException ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.warn("Acceso denegado - traceId: {}", traceId);
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.FORBIDDEN);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/authorization"));
        problemDetail.setTitle("Acceso Denegado");
        problemDetail.setDetail("No tiene permisos para acceder a este recurso");
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(problemDetail);
    }
    
    /**
     * Maneja todos los demás errores no manejados.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleGenericException(
            Exception ex, WebRequest request) {
        
        String traceId = getTraceId();
        logger.error("Error interno del servidor - traceId: {}", traceId, ex);
        
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problemDetail.setType(URI.create("https://api.catalogo.com/errors/internal"));
        problemDetail.setTitle("Error Interno del Servidor");
        problemDetail.setDetail("Ocurrió un error inesperado. Por favor, contacte al administrador.");
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("instance", request.getDescription(false));
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problemDetail);
    }
    
    /**
     * Determina el HttpStatus basado en el código de error del dominio.
     */
    private HttpStatus determineHttpStatus(String codigo) {
        if (codigo == null) {
            return HttpStatus.INTERNAL_SERVER_ERROR;
        }
        
        return switch (codigo) {
            case "NOT_FOUND" -> HttpStatus.NOT_FOUND;
            case "VALIDACION_ERROR" -> HttpStatus.BAD_REQUEST;
            case "CONFLICT" -> HttpStatus.CONFLICT;
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }
}
