package com.groupe.isi.ecommercemaven.tests;

import com.groupe.isi.ecommercemaven.dto.AchatsDto;
import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.interfaces.IAchatsService;
import com.groupe.isi.ecommercemaven.services.interfaces.IProduitsService;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TestAchatsService {
    private final Logger logger = LoggerFactory.getLogger(TestAchatsService.class);
    private AchatsDto achatsDto;

    @Autowired
    private IAchatsService achatsService;

    @Autowired
    private IProduitsService produitsService;

    @Autowired
    private IUsersService usersService;

    @BeforeEach
    void setUp() throws ParseException {
        // Creation et insertion du produit
        ProduitsDto produit = new ProduitsDto();
        produit.setRef("Ref" + System.currentTimeMillis());
        produit.setStock(Math.random() * 100);
        produit.setName("Produit" + System.currentTimeMillis());

        produitsService.createProduits(produit);

        // Creation d'un User
        UsersDto user = new UsersDto();
        user.setEmail("user" + System.currentTimeMillis() + "@test.com");
        user.setPassword("passer123");

        usersService.register(user);

        // Creation de l'achat lie au produit
        achatsDto = new AchatsDto();
        achatsDto.setQuantity(30.0);
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Date date = df.parse("2026-04-13");
        achatsDto.setDateP(date);

        achatsDto.setProduct(produit);
        achatsDto.setUser(user);

        logger.info("Configuration initiale pour les tests d'AchatsService effectue");

    }

    @Test
    void testCreateAchats() {
        logger.info("Test de creation d'un achats");
        AchatsDto created = achatsService.createAchats(achatsDto);
        assertNotNull(created, "L'achat doit etre cree avec succes");
        assertEquals(30.0, created.getQuantity());
    }

    @Test
    void testUpdateAchats() {

        logger.info("Test de mise a jour d'un achats");
        AchatsDto created = achatsService.createAchats(achatsDto);
        created.setQuantity(30.0);
        AchatsDto updated = achatsService.updateAchats(created);
        assertNotNull(updated, "L'achat doit etre a mis a jour d'un achats");
        assertEquals(30.0, updated.getQuantity());
    }
    @Test
    void testDeleteAchats() {
        logger.info("Test suppression d'un achats");
        AchatsDto created = achatsService.createAchats(achatsDto);
        boolean deleted = achatsService.deleteAchats(created.getId());
        assertTrue(deleted,"L'achat doit etre supprime avec succes");
    }
    @Test
    void testGetAllAchats() {
        logger.info("Test recuperation de tous les achats");
        achatsService.createAchats(achatsDto);
        List<AchatsDto> all = achatsService.getAllAchats();
        assertNotNull(all,"La liste des achats ne doit pas etre vide");
    }
    @Test
    void testGetAllProduits() {
        logger.info("Test recuperation d'un achats par ID");
        AchatsDto created = achatsService.createAchats(achatsDto);
        AchatsDto found = achatsService.findAchatsById(created.getId());
        assertNotNull(found,"L'achat doit etre trouve par son ID");
        assertEquals(created.getId(), found.getId());
    }
}
