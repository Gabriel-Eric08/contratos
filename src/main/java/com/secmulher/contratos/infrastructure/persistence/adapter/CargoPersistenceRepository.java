package com.secmulher.contratos.infrastructure.persistence.adapter;

import java.util.List;

import org.springframework.stereotype.Component;

import com.secmulher.contratos.domain.model.Cargo;
import com.secmulher.contratos.domain.repository.CargoRepository;
import com.secmulher.contratos.infrastructure.persistence.entity.CargoEntity;
import com.secmulher.contratos.infrastructure.persistence.repository.JpaCargoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CargoPersistenceRepository implements CargoRepository {
    private final JpaCargoRepository jpaCargoRepository;

    @Override
    public Cargo save(Cargo cargo) {
        CargoEntity cargoEntity = new CargoEntity();
        cargoEntity.setNome(cargo.getNome());
        cargoEntity.setDescricao(cargo.getDescricao());
        cargoEntity.setSistema_id(cargo.getSistema_id());

        CargoEntity savedEntity = jpaCargoRepository.save(cargoEntity);
        cargo.setId(savedEntity.getId());
        return cargo;
    }

    @Override
    public List<Cargo> findAll() {
        List<CargoEntity> entities = jpaCargoRepository.findAll();
        List<Cargo> cargos = entities.stream().map(entity ->{
            Cargo cargo = new Cargo();
            cargo.setDescricao(entity.getDescricao());
            cargo.setId(entity.getId());
            cargo.setNome(entity.getNome());
            cargo.setSistema_id(entity.getSistema_id());
            return cargo;
        }).toList();

        return cargos;
    }
}
