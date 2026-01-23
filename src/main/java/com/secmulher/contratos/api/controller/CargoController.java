package com.secmulher.contratos.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.secmulher.contratos.api.dto.CargoRequest;
import com.secmulher.contratos.domain.model.Cargo;
import com.secmulher.contratos.usecase.RegisterCargoUseCase;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cargos")
@RequiredArgsConstructor
public class CargoController {

    private final RegisterCargoUseCase registerCargoUseCase;

    @PostMapping("/register")
    public ResponseEntity<String> registerCargo (@RequestBody CargoRequest cargoRequest){
        Cargo cargo = new Cargo();

        cargo.setSistema_id(cargoRequest.sistema_id());
        cargo.setNome(cargoRequest.nome());
        cargo.setDescricao(cargoRequest.descricao());

        registerCargoUseCase.registerCargo(cargo);

        return ResponseEntity.ok("Cargo registered successfully");
    }

}
