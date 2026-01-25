package com.secmulher.contratos.api.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.secmulher.contratos.api.dto.CargoRequest;
import com.secmulher.contratos.domain.model.Cargo;
import com.secmulher.contratos.usecase.cargo.FindAllCargosUseCase;
import com.secmulher.contratos.usecase.cargo.RegisterCargoUseCase;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cargos")
@RequiredArgsConstructor
public class CargoController {

    private final RegisterCargoUseCase registerCargoUseCase;
    private final FindAllCargosUseCase findAllCargosUseCase;

    @PostMapping("/register")
    public ResponseEntity<String> registerCargo (@RequestBody CargoRequest cargoRequest){
        Cargo cargo = new Cargo();

        cargo.setSistema_id(cargoRequest.sistema_id());
        cargo.setNome(cargoRequest.nome());
        cargo.setDescricao(cargoRequest.descricao());

        registerCargoUseCase.registerCargo(cargo);

        return ResponseEntity.ok("Cargo registered successfully");
    }

    @GetMapping("/")
    public ResponseEntity<List<Cargo>> getAll() {
        List<Cargo> cargos = findAllCargosUseCase.findAll();
        return ResponseEntity.ok(cargos);
    }

}
