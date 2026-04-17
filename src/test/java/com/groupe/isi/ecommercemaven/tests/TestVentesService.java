package com.groupe.isi.ecommercemaven.tests;

import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.dto.VentesDto;
import com.groupe.isi.ecommercemaven.services.VentesService;
import com.groupe.isi.ecommercemaven.services.interfaces.IProduitsService;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TestVentesService {
    private final Logger logger = LoggerFactory.getLogger(TestVentesService.class);

    @Autowired
    private VentesService service;

    @Autowired
    private IUsersService usersService;

    @Autowired
    private IProduitsService produitsService;
    private VentesDto ventesDto;

    @BeforeEach
    void setUp() throws ParseException {
        /// Initialisation d'un utilisateur pour les tests
        UsersDto user = new UsersDto();
        user.setEmail("user" + System.currentTimeMillis() + "@test.com");
        user.setPassword("passer123");
        usersService.register(user);

        /// Initialisation d'un produit pour les tests
        ProduitsDto produit = new ProduitsDto();
        produit.setRef("REF" + System.currentTimeMillis());
        produit.setStock(Math.random() * 500);
        produit.setName("Produit" + System.currentTimeMillis());
        produit.setUser(user);
        produitsService.createProduits(produit);

        /// Initialisation d'une vente lie au produit
        ventesDto = new VentesDto();
        ventesDto.setQuantity(Math.random() * 500);
        Date date = java.sql.Date.valueOf("2026-04-14");
        ventesDto.setDateP(date);
        ventesDto.setProduct(produit);
        ventesDto.setUser(user);

        logger.info("Configuration initiale pour les tests de VentesServices effectuée");
    }
    @Test
    void testCreateVentes() {
        logger.info("Test de creation d'une vente via service");
        VentesDto created = service.createVentes(ventesDto);
        assertNotNull(created,"la vente doit etre creee avec succes");
        assertEquals(ventesDto.getQuantity(), created.getQuantity());
    }

    @Test
    void testUpdateVentes() {
        logger.info("Test de mise a jour d'une vente via service");
        VentesDto created = service.createVentes(ventesDto);
        created.setQuantity(300.0);

        VentesDto updated = service.updateVentes(created);
        assertNotNull(updated,"la vente doit etre mis a jour avec succes");
        assertEquals(300.0, updated.getQuantity(), 0.001);

    }
    @Test
    void testDeleteVentes() {
        logger.info("Test de suppression d'une vente via service");
        VentesDto created = service.createVentes(ventesDto);
        boolean deleted = service.deleteVentes(created.getId());

        assertTrue(deleted,"la vente doit etre supprime avec succes");
    }
    @Test
    void testFindVentesById() {
        logger.info("Test de recherche d'une  ventes");
        VentesDto created = service.createVentes(ventesDto);
        VentesDto found = service.findVentesById(created.getId());

        assertNotNull(found);
    }

    @Test
    void testGetAllVentes() {
        logger.info("Test de recuperation de toutes les ventes via service");
        List<VentesDto> all = service.getAllVentes();
        assertNotNull(all,"la liste des ventes ne doit pas etre nulle");
    }
}
