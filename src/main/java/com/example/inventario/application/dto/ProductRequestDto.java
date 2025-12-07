package com.example.inventario.application.dto;

public class ProductRequestDto {
    public String name;
    public String brand;
    public double price;
    public int cantidad;
    public Long sucursalId;

    public ProductRequestDto() {
    }

    public ProductRequestDto(String name, String brand, double price, int cantidad, Long sucursalId) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.cantidad = cantidad;
        this.sucursalId = sucursalId;
    }
}