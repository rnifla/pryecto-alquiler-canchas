package pe.com.rodrigo.app.domain.dto;

import pe.com.rodrigo.app.domain.entity.TipoCancha;

import java.math.BigDecimal;

public class CanchaDTO {
    public Long id;
    public String nombre;
    public TipoCancha tipo;
    public String direccion;
    public BigDecimal precioPorHora;
    public String estado;
}

