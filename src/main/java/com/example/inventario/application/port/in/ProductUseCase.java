package com.example.inventario.application.port.in;

import com.example.inventario.application.dto.ProductDto;
import com.example.inventario.application.dto.ProductRequestDto;

import java.util.List;
import java.util.Optional;

public interface ProductUseCase {
    List<ProductDto> getProductsBySucursalId(Long sucursalId);
    Optional<ProductDto> getProductByIdAndSucursalId(Long id, Long sucursalId);
    ProductDto createProduct(ProductRequestDto productRequestDto, Long sucursalId);
    ProductDto updateProduct(Long id, ProductRequestDto productRequestDto, Long sucursalId);
    void deleteProduct(Long id, Long sucursalId);

    // ✅ Nuevo método para obtener todos los productos
    List<ProductDto> getAllProducts();
}
