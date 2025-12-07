package com.example.inventario.infrastructure.adapters.jpa;

import com.example.inventario.infrastructure.adapters.entity.InventarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InventarioJpaRepository extends JpaRepository<InventarioEntity, Long> {
    List<InventarioEntity> findBySucursalId(Long sucursalId);
    Optional<InventarioEntity> findByIdAndSucursalId(Long id, Long sucursalId);
    void deleteByIdAndSucursalId(Long id, Long sucursalId);
}
