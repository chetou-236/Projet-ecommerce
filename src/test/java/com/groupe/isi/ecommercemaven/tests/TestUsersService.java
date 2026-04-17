package com.groupe.isi.ecommercemaven.tests;

import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TestUsersService {

    private final Logger logger = LoggerFactory.getLogger(TestUsersService.class);

    @Autowired
    private IUsersService usersService;

    private UsersDto usersDto;

    @BeforeEach
    void setUp() {
        usersDto = new UsersDto();
        usersDto.setEmail("UerTst" + System.currentTimeMillis() + "@gmail.com");
        usersDto.setPassword("passer123");

        logger.info("Configuration initiale pour les tests UsersService");
    }

    @Test
    void testRegister() {
        logger.info("Test d'inscription d'un utilisateur");

        boolean created = usersService.register(usersDto);

        assertTrue(created, "L'utilisateur doit être créé avec succès");
    }

    @Test
    void testLogin() {
        logger.info("Test de login utilisateur");

        usersService.register(usersDto);

        UsersDto loggedUser = usersService.login(
                usersDto.getEmail(),
                usersDto.getPassword()
        );

        assertNotNull(loggedUser, "Le login doit réussir");
        assertEquals(usersDto.getEmail(), loggedUser.getEmail());
    }

    @Test
    void testGetAllUsers() {
        logger.info("Test récupération de tous les utilisateurs");

        usersService.register(usersDto);

        List<UsersDto> usersList = usersService.getAllUsers();

        assertNotNull(usersList, "La liste ne doit pas être nulle");
        assertTrue(usersList.size() > 0, "La liste doit contenir au moins un utilisateur");
    }

    @Test
    void testLoginFail() {
        logger.info("Test login avec mauvais mot de passe");

        usersService.register(usersDto);

        UsersDto loggedUser = usersService.login(
                usersDto.getEmail(),
                "wrongPassword"
        );

        assertNull(loggedUser, "Le login doit échouer avec mauvais mot de passe");
    }
}
