package com.codeup.catalogo.dominio.comun.excepcion;

/**
 * Excepción de dominio para errores de negocio.
 * No depende de frameworks externos.
 */
public class DominioExcepcion extends RuntimeException {
    
    private final String codigo;
    
    public DominioExcepcion(String mensaje) {
        super(mensaje);
        this.codigo = "DOMINIO_ERROR";
    }
    
    public DominioExcepcion(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }
    
    public String getCodigo() {
        return codigo;
    }
}

