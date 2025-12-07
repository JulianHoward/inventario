package com.example.inventario.infrastructure.controllers;

import com.example.inventario.application.dto.ProductDto;
import com.example.inventario.application.dto.ProductRequestDto;
import com.example.inventario.application.port.in.ProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductUseCase productUseCase;

    @Value("${sucursal.id}")
    private Long sucursalId;

    // Productos de la sucursal fija
    @GetMapping
    public List<ProductDto> getAllBySucursal() {
        return productUseCase.getProductsBySucursalId(sucursalId);
    }

    // ✅ Nuevo endpoint: todos los productos sin filtrar
    @GetMapping("/all")
    public List<ProductDto> getAllProducts() {
        return productUseCase.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getById(@PathVariable Long id) {
        return productUseCase.getProductByIdAndSucursalId(id, sucursalId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProductDto create(@RequestBody ProductRequestDto productRequest) {
        return productUseCase.createProduct(productRequest, productRequest.sucursalId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> update(
            @PathVariable Long id,
            @RequestBody ProductRequestDto productRequest) {
        try {
            ProductDto updatedProduct = productUseCase.updateProduct(id, productRequest, sucursalId);
            return ResponseEntity.ok(updatedProduct);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            productUseCase.deleteProduct(id, sucursalId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}