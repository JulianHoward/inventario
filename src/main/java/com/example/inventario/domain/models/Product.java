package com.example.inventario.domain.models;

import com.example.inventario.domain.valueObjects.BrandValue;
import com.example.inventario.domain.valueObjects.CantidadValue;
import com.example.inventario.domain.valueObjects.PriceValue;
import com.example.inventario.domain.valueObjects.ProductNameValue;
import com.example.inventario.domain.valueObjects.SucursalIdValue;

public class Product {

    private Long id;
    private ProductNameValue name;
    private BrandValue brand;
    private PriceValue price;
    private CantidadValue cantidad;
    private SucursalIdValue sucursalId;


    public Product() {
    }

    public Product(Long id, String name, String brand, double price, int cantidad, Long sucursalId) {
        this.id = id;
        this.name = new ProductNameValue(name);
        this.brand = new BrandValue(brand);
        this.price = new PriceValue(price);
        this.cantidad = new CantidadValue(cantidad);
        this.sucursalId = new SucursalIdValue(sucursalId);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name.getValue();
    }

    public String getBrand() {
        return brand.getValue();
    }

    public double getPrice() {
        return price.getValue();
    }

    public int getCantidad() {
        return cantidad.getValue();
    }

    public Long getSucursalId() {
        return sucursalId.getValue();
    }

    public Product withUpdatedInfo(String name, String brand, double price, int cantidad) {
        return new Product(
                this.id,
                name != null ? name : this.getName(),
                brand != null ? brand : this.getBrand(),
                price >= 0 ? price : this.getPrice(),
                cantidad >= 0 ? cantidad : this.getCantidad(),
                this.getSucursalId()
        );
    }
}