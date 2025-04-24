package com.celestriastudios.challengeweek;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.celestriastudios.challengeweek.controllers.UserController;
import com.celestriastudios.challengeweek.dao.UserDAO;
import com.celestriastudios.challengeweek.dto.RoleResponse;
import com.celestriastudios.challengeweek.services.PointService;
import com.celestriastudios.challengeweek.services.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class TestUserController {
    @Mock
    private UserDAO userDAO;
    @Mock
    private UserService userService;
    @Mock
    private PointService pointService;

    @InjectMocks
    private UserController userController;

    @Test
    public void should_return_role_from_valid_token() {
        // Arrange
        String role = "ADMIN_ROLE";

        String token = JWT.create()
                .withClaim("role", role)
                .sign(Algorithm.HMAC256("${jwt.secret}"));

        // Act
        ResponseEntity<RoleResponse> response = userController.getRoleFromToken(token);

        // Assert
        assertThat(response.getStatusCode(), is(HttpStatus.OK));
        assertThat(response.getBody().getRole(), is(role));
    }

    @Test
    public void should_throw_exception_for_invalid_token_secret() {
        // Arrange

        String invalidToken = JWT.create()
                .withClaim("role", "ADMIN_ROLE")
                .sign(Algorithm.HMAC256("wrong-secret"));

        //Act
        ResponseStatusException responseStatusException = assertThrows(ResponseStatusException.class, () -> {
            userController.getRoleFromToken(invalidToken);
        });

        // Assert
        assertThat(responseStatusException.getMessage(),
                containsString("Invalid token"));
    }

}
