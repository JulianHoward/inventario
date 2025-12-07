package com.example.inventario.domain.valueObjects;

import java.util.Objects;

public class CantidadValue {
    private final Integer value;

    public CantidadValue(Integer value) {
        if (value == null || value < 0) {
            throw new IllegalArgumentException("Cantidad must be a non-negative number.");
        }
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CantidadValue that = (CantidadValue) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
