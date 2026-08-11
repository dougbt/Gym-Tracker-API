package io.github.dougbt.gymtracker.application.service;

import io.github.dougbt.gymtracker.application.port.out.UserRepository;
import io.github.dougbt.gymtracker.domain.user.User;
import io.github.dougbt.gymtracker.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CreateUserServiceTest {

    @Mock
    UserRepository userRepository;

    CreateUserService createUserService;

    @BeforeEach
    void setUp() {
        createUserService = new CreateUserService(userRepository);
    }

    @Test
    void shouldCreateANewUser() {
        String email = "doug@example.com";
        String passwordHash = "hashedPassword";
        UserRole role = UserRole.ALUNO;

        given(userRepository.save(any(User.class)))
                .willAnswer(invocation -> invocation.getArgument(0));

        User userCreated = createUserService.execute(email, passwordHash, role);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());

        User savedUser = userCaptor.getValue();

        assertNotNull(savedUser);
        assertSame(savedUser, userCreated);
    }
}
