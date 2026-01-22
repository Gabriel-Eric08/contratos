package com.secmulher.contratos.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.secmulher.contratos.infrastructure.persistence.entity.UserEntity;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {}