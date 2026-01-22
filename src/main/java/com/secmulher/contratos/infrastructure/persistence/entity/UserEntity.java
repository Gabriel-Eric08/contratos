package com.secmulher.contratos.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter @Setter
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Use Long (Wrapper)
    
    private String nome; // Se o nome da coluna é igual ao atributo, @Column é opcional
    private String email;

    @Column(name = "senha_hash")
    private String senhaHash; // Use camelCase no Java, o Hibernate converte para snake_case no banco

    private int ativo;

    @Column(name = "criado_em")
    private java.time.LocalDateTime criadoEm; // Use LocalDateTime
}