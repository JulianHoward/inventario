package com.example.inventario.application.dto;

public class ProductDto {
    public Long id;
    public String name;
    public String brand;
    public double price;
    public int cantidad;
    public Long sucursalId;

    public ProductDto(Long id, String name, String brand, double price, int cantidad, Long sucursalId) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.cantidad = cantidad;
        this.sucursalId = sucursalId;
    }
}