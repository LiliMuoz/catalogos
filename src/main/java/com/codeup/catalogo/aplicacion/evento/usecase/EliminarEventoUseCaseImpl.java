package com.codeup.catalogo.aplicacion.evento.usecase;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.evento.puerto.entrada.EliminarEventoUseCase;
import com.codeup.catalogo.dominio.evento.puerto.salida.EventRepositoryPort;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para eliminar un evento.
 */
@Transactional(propagation = Propagation.REQUIRED)
public class EliminarEventoUseCaseImpl implements EliminarEventoUseCase {
    
    private final EventRepositoryPort eventRepositoryPort;
    
    public EliminarEventoUseCaseImpl(EventRepositoryPort eventRepositoryPort) {
        this.eventRepositoryPort = eventRepositoryPort;
    }
    
    @Override
    public void ejecutar(Long id) {
        if (!eventRepositoryPort.existsById(id)) {
            throw new DominioExcepcion("NOT_FOUND", "Evento no encontrado con id " + id);
        }
        eventRepositoryPort.deleteById(id);
    }
}

