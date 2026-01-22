package com.secmulher.contratos.domain.repository;
import com.secmulher.contratos.domain.model.User;

public interface UserRepository {
    User save(User user);
}
