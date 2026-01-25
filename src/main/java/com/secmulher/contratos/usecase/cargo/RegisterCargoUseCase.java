package com.secmulher.contratos.usecase.cargo;
import org.springframework.stereotype.Service;
import com.secmulher.contratos.domain.repository.CargoRepository;
import lombok.RequiredArgsConstructor;
import com.secmulher.contratos.domain.model.Cargo;

@Service
@RequiredArgsConstructor
public class RegisterCargoUseCase {
    private final CargoRepository cargoRepository;

    public Cargo registerCargo(Cargo cargo) {
        return cargoRepository.save(cargo);
    }
}
