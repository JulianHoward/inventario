package com.example.inventario.domain.valueObjects;

import java.util.Objects;

public class SucursalIdValue {
    private final Long value;

    public SucursalIdValue(Long value) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Sucursal ID must be a positive number.");
        }
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SucursalIdValue that = (SucursalIdValue) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
