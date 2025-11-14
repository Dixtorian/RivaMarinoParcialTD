package com.rober.producto.dto;

public class ProductoDTO {
    private Integer idProductoDTO;
    private String nombreDTO;
    private Double precioDTO;

    public Integer getIdProductoDTO() {
        return idProductoDTO;
    }

    public void setIdProductoDTO(Integer idProductoDTO) {
        this.idProductoDTO = idProductoDTO;
    }

    public String getNombreDTO() {
        return nombreDTO;
    }

    public void setNombreDTO(String nombreDTO) {
        this.nombreDTO = nombreDTO;
    }

    public Double getPrecioDTO() {
        return precioDTO;
    }

    public void setPrecioDTO(Double precioDTO) {
        this.precioDTO = precioDTO;
    }
}
