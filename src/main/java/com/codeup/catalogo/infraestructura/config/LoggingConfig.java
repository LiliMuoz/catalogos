package com.codeup.catalogo.infraestructura.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * Filtro para agregar traceId a los logs usando MDC (Mapped Diagnostic Context).
 * Se ejecuta antes que otros filtros para asegurar que el traceId esté disponible.
 */
@Component
@Order(1)
public class LoggingConfig extends OncePerRequestFilter {
    
    private static final String TRACE_ID_HEADER = "X-Trace-Id";
    private static final String TRACE_ID_MDC = "traceId";
    
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        
        // Obtener traceId del header o generar uno nuevo
        String traceId = request.getHeader(TRACE_ID_HEADER);
        if (traceId == null || traceId.isEmpty()) {
            traceId = UUID.randomUUID().toString();
        }
        
        // Agregar traceId al MDC para que esté disponible en todos los logs
        MDC.put(TRACE_ID_MDC, traceId);
        
        // Agregar traceId al header de respuesta
        response.setHeader(TRACE_ID_HEADER, traceId);
        
        try {
            filterChain.doFilter(request, response);
        } finally {
            // Limpiar MDC después de la petición
            MDC.clear();
        }
    }
}

