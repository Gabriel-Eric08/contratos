package com.secmulher.contratos.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.secmulher.contratos.api.dto.UserRequest;
import com.secmulher.contratos.domain.model.User;
import com.secmulher.contratos.usecase.user.RegisterUserUseCase;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final RegisterUserUseCase registerUserUseCase;

    @PostMapping
    @RequestMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRequest userRequest){
        User user = new User();

        user.setNome(userRequest.nome());
        user.setEmail(userRequest.email());
        user.setSenha_hash(userRequest.senha_hash());
        user.setAtivo(userRequest.ativo());
        user.setCriado_em(userRequest.criado_em());

        registerUserUseCase.registerUser(user);

        return ResponseEntity.ok("User registered successfully");
    }

}
