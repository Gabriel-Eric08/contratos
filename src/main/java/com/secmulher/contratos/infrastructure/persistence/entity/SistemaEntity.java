package com.secmulher.contratos.infrastructure.persistence.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "sistemas")
@Getter@Setter
public class SistemaEntity {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String codigo;

    private int ativo;

    @Column(name = "criado_em")
    private java.time.LocalDateTime criadoEm;

    @ManyToMany
    @JoinTable(
        name = "usuario_sistema",
        joinColumns = @JoinColumn(name="sistema_id"),
        inverseJoinColumns = @JoinColumn(name="usuario_id")
    )
    private List<UserEntity> users;
}
