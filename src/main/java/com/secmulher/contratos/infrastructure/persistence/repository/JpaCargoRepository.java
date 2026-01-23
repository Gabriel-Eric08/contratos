package com.secmulher.contratos.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.secmulher.contratos.infrastructure.persistence.entity.CargoEntity;

public interface JpaCargoRepository extends JpaRepository<CargoEntity, Long> {}