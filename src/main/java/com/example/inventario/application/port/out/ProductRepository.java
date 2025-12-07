package com.example.inventario.application.port.out;

import com.example.inventario.domain.models.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findBySucursalId(Long sucursalId);
    Optional<Product> findByIdAndSucursalId(Long id, Long sucursalId);
    Product save(Product product);
    Product update(Long id, Product product);
    void deleteByIdAndSucursalId(Long id, Long sucursalId);

    // ✅ Nuevo método para obtener todos los productos
    List<Product> findAll();
}
