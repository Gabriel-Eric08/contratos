package com.secmulher.contratos.domain.repository;

import java.util.List;
import com.secmulher.contratos.domain.model.Cargo;

public interface CargoRepository {
    Cargo save(Cargo cargo);

    List<Cargo> findAll();
}
