package com.secmulher.contratos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Cargo {

    private long id;
    private long sistema_id;
    private String nome;
    private String descricao;
}
