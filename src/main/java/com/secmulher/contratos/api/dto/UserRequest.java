package com.secmulher.contratos.api.dto;

public record UserRequest(String nome, String email, String senha_hash, int ativo, java.time.LocalDateTime criado_em) {}