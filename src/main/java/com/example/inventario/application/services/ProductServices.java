package com.example.inventario.application.services;

import com.example.inventario.application.dto.ProductDto;
import com.example.inventario.application.dto.ProductRequestDto;
import com.example.inventario.application.port.in.ProductUseCase;
import com.example.inventario.application.port.out.ProductRepository;
import com.example.inventario.domain.models.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServices implements ProductUseCase {
    private final ProductRepository productRepository;

    @Value("${sucursal.id}")
    private Long sucursalId;

    public ProductServices(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductDto> getProductsBySucursalId(Long sucursalId) {
        return productRepository.findBySucursalId(sucursalId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProductDto> getProductByIdAndSucursalId(Long id, Long sucursalId) {
        return productRepository.findByIdAndSucursalId(id, sucursalId)
                .map(this::toDto);
    }

    @Override
    public ProductDto createProduct(ProductRequestDto productRequestDto, Long sucursalId) {
        Product product = new Product(null, productRequestDto.name, productRequestDto.brand, productRequestDto.price,
                productRequestDto.cantidad, sucursalId);
        return toDto(productRepository.save(product));
    }

    @Override
    public ProductDto updateProduct(Long id, ProductRequestDto productRequestDto, Long sucursalId) {
        Product product = new Product(id, productRequestDto.name, productRequestDto.brand, productRequestDto.price,
                productRequestDto.cantidad, sucursalId);
        return toDto(productRepository.update(id, product));
    }

    @Override
    public void deleteProduct(Long id, Long sucursalId) {
        productRepository.deleteByIdAndSucursalId(id, sucursalId);
    }

    private ProductDto toDto(Product product) {
        return new ProductDto(product.getId(), product.getName(), product.getBrand(), product.getPrice(),
                product.getCantidad(), product.getSucursalId());
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductDto(
                        product.getId(),
                        product.getName(),
                        product.getBrand(),
                        product.getPrice(),
                        product.getCantidad(),
                        product.getSucursalId()))
                .toList();
    }

}