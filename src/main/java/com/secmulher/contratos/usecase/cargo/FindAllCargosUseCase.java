package com.secmulher.contratos.usecase.cargo;

import java.util.List;
import org.springframework.stereotype.Service;
import com.secmulher.contratos.domain.model.Cargo;
import com.secmulher.contratos.domain.repository.CargoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FindAllCargosUseCase {
    private final CargoRepository cargoRepository;

    public List<Cargo> findAll(){
        return cargoRepository.findAll();
    }
}
