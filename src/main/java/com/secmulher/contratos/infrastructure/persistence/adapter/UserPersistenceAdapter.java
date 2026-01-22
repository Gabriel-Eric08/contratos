package com.secmulher.contratos.infrastructure.persistence.adapter; // Verifique se a pasta tem esse 'n' extra

import com.secmulher.contratos.domain.model.User;
import com.secmulher.contratos.domain.repository.UserRepository; // Importe a interface!
import com.secmulher.contratos.infrastructure.persistence.entity.UserEntity;
import com.secmulher.contratos.infrastructure.persistence.repository.JpaUserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepository { // <--- ADICIONE ISSO
    private final JpaUserRepository jpaUserRepository;

    @Override // <--- Boa prática: indica que você está cumprindo o contrato da interface
    public User save(User user) {
        UserEntity userEntity = new UserEntity();
        userEntity.setNome(user.getNome());
        userEntity.setEmail(user.getEmail());
        userEntity.setSenhaHash(user.getSenha_hash());
        userEntity.setAtivo(user.getAtivo());
        userEntity.setCriadoEm(user.getCriado_em());

        UserEntity savedEntity = jpaUserRepository.save(userEntity);
        user.setId(savedEntity.getId());
        return user;
    }
}