package com.secmulher.contratos.usecase.user;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.secmulher.contratos.domain.repository.UserRepository;
import com.secmulher.contratos.domain.model.User;

@Service
@RequiredArgsConstructor
public class RegisterUserUseCase {
    private final UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

}
