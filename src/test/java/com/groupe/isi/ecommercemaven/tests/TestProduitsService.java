package com.groupe.isi.ecommercemaven.tests;

import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.interfaces.IProduitsService;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.text.ParseException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TestProduitsService {
    private final Logger logger = LoggerFactory.getLogger(TestProduitsService.class);

    @Autowired
    private IProduitsService service;

    private ProduitsDto produitsDto;

    @Autowired
    private IUsersService usersService;

    @BeforeEach
    void setUp() throws ParseException {
        /// Initialisation d'un utilisateur pour les tests
        UsersDto user = new UsersDto();
        user.setEmail("user" + System.currentTimeMillis() + "@test.com");
        user.setPassword("passer123");
        usersService.register(user);

        /// Initialisation d'un produit pour les tests
        produitsDto = new ProduitsDto();
        produitsDto.setName("Produit " + System.currentTimeMillis());
        produitsDto.setRef("Ref " + System.currentTimeMillis());
        produitsDto.setStock(Math.random() * 100);
        produitsDto.setUser(user);
        logger.info("Configuration initiale pour les tests de ProduitsService effectuee");

    }
    @Test
    void testCreateProduit() {
        logger.info("Test de creation d'un produit via service");
        ProduitsDto created = service.createProduits(produitsDto);
        assertNotNull(created,"Le produit doit etre cree avec succes");
        assertEquals(produitsDto.getName(),created.getName());
    }
    @Test
    void testUpdateProduit() {
        logger.info("Test de mise a jour d'un produit via service");
        ProduitsDto produit =  new ProduitsDto();
        produit.setRef("Ref " + System.currentTimeMillis());
        produit.setName("Produit " + System.currentTimeMillis());
        produit.setStock(Math.random() * 100);
        service.createProduits(produit);

        produit.setStock(100.0);
        ProduitsDto updated = service.updateProduits(produit);
        assertNotNull(updated,"Le produit doit etre mis a jour  avec succes");
        assertEquals(100.0,updated.getStock());
    }
    @Test
    void testDeleteProduit() {
        logger.info("Test de suppression d'un produit via service");
        service.createProduits(produitsDto);
        boolean deleted = service.deleteProduits(produitsDto.getRef());
        assertTrue(deleted, "Le produit doit etre supprime avec succes");
    }
    @Test
    void testFindAllProduits() {
        logger.info("Test de recherche d'un produit par ID via service");
        ProduitsDto found = service.findProduitsByRef("REF_INEXISTANT");
        assertNull(found,"Aucun produit ne doit etre trouve");
    }
    @Test
    void testFindGetAllProduit() {
        logger.info("Test de recuperation de tous les produits via service");
        List<ProduitsDto> all = service.getAllProduits();
        assertNotNull(all,"la liste des produits via service");
    }
}
