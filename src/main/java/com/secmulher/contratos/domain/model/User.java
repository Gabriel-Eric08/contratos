package com.secmulher.contratos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    private long id;
    private String nome;
    private String email;
    private String senha_hash;
    private int ativo;
    private java.time.LocalDateTime criado_em;
}
