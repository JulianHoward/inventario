package com.example.inventario.infrastructure.adapters.jpa;

import com.example.inventario.application.port.out.ProductRepository;
import com.example.inventario.domain.models.Product;
import com.example.inventario.infrastructure.adapters.entity.InventarioEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@AllArgsConstructor
public class InventarioRepositoryAdapter implements ProductRepository {
    private final InventarioJpaRepository inventarioJpaRepository;
    private final InventarioMapper inventarioMapper;

    @Override
    public List<Product> findBySucursalId(Long sucursalId) {
        return inventarioJpaRepository.findBySucursalId(sucursalId).stream()
                .map(inventarioMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findByIdAndSucursalId(Long id, Long sucursalId) {
        return inventarioJpaRepository.findByIdAndSucursalId(id, sucursalId)
                .map(inventarioMapper::toModel);
    }

    @Override
    public Product save(Product product) {
        InventarioEntity entity = inventarioMapper.toEntity(product);
        return inventarioMapper.toModel(inventarioJpaRepository.save(entity));
    }

    @Override
    public Product update(Long id, Product product) {
        InventarioEntity entity = inventarioMapper.toEntity(product);
        entity.setId(id); // Ensure the ID is set for update
        return inventarioMapper.toModel(inventarioJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public void deleteByIdAndSucursalId(Long id, Long sucursalId) {
        inventarioJpaRepository.deleteByIdAndSucursalId(id, sucursalId);
    }

    @Override
    public List<Product> findAll() {
        return inventarioJpaRepository.findAll().stream()
                .map(inventarioMapper::toModel)
                .collect(Collectors.toList());
    }
}
