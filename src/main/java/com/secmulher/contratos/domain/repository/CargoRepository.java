package com.secmulher.contratos.domain.repository;

import com.secmulher.contratos.domain.model.Cargo;

public interface CargoRepository {
    Cargo save(Cargo cargo);
}
