package com.example.inventario.infrastructure.adapters.jpa;

import com.example.inventario.domain.models.Product;
import com.example.inventario.infrastructure.adapters.entity.InventarioEntity;
import org.springframework.stereotype.Component;

@Component
public class InventarioMapper {

    public InventarioEntity toEntity(Product product) {
        return new InventarioEntity(
                product.getId(),
                product.getSucursalId(),
                product.getName(),
                product.getBrand(),
                product.getPrice(),
                product.getCantidad()
        );
    }

    public Product toModel(InventarioEntity entity) {
        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getBrand(),
                entity.getPrice(),
                entity.getCantidad(),
                entity.getSucursalId()
        );
    }
}
