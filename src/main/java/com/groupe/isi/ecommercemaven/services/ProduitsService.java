package com.groupe.isi.ecommercemaven.services;

import com.groupe.isi.ecommercemaven.dao.IProduitsRepository;
import com.groupe.isi.ecommercemaven.dao.ProduitsRepository;
import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.entities.Produits;
import com.groupe.isi.ecommercemaven.mappers.ProduitsMapper;
import com.groupe.isi.ecommercemaven.services.interfaces.IProduitsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class ProduitsService implements IProduitsService {
    private static final Logger logger = LoggerFactory.getLogger(ProduitsService.class);

    private final ProduitsMapper produitsMapper = new ProduitsMapper();
    private final IProduitsRepository iProduitsRepository = new ProduitsRepository();

    @Override
    public ProduitsDto createProduits(ProduitsDto produitsDto) {
        logger.debug("creation d'un Produit");
        try{
            boolean isCreated = iProduitsRepository.create(produitsMapper.toProduitsEntity(produitsDto));
            if(isCreated){
                logger.info("Produit cree avec succes: {}", produitsDto);
                return produitsDto;
            } else {
                logger.warn("Produit cree n'existe pas: {}", produitsDto);
                return null;
            }
        } catch (Exception e) {

            logger.error("Erreur lors de la creaion du produit: {}", e.getMessage());
            return null;
        }
    }

    @Override
    public ProduitsDto updateProduits(ProduitsDto produitsDto) {
        logger.debug("Mise a jour  d'un Produit");
        try {
            boolean isUpdate = iProduitsRepository.update(produitsMapper.toProduitsEntity(produitsDto));
            if(isUpdate){
                logger.info("Produit update avec succes: {}", produitsDto);
                return produitsDto;
            } else {
                logger.warn("Produit update n'existe pas: {}", produitsDto);
                return null;
            }
        } catch (Exception e) {

            logger.error("Erreur lors de la modification du Produit: {}", e.getMessage());
            return null;
        }
    }

    @Override
    public boolean deleteProduits(String ref) {
        logger.debug("Suppression  d'un Produit");
        try{
            boolean isDeleted = iProduitsRepository.deleteById(ref);
            if(isDeleted){
                logger.info("Produit supprime avec succes: {}", ref);
                return true;
            } else {
                logger.warn("Produit supprime n'existe pas: {}", ref);
                return false;
            }
        } catch (Exception e) {

            logger.error("Erreur lors de la suppression du Produit: {}", e.getMessage());
            return false;
        }
    }

    @Override
    public ProduitsDto findProduitsByRef(String ref) {
        logger.debug("Recherche  d'un Produit par reference ");
        try {
            Produits produits = iProduitsRepository.findById(ref);
            if(produits != null){
                logger.info("Produit trouve avec succes: {}", ref);
                return produitsMapper.toProduitsDto(produits);
            } else {
                logger.warn("Produit trouve n'existe pas: {}", ref);
                return null;
            }

        } catch (Exception e) {

            logger.error("Erreur lors de la recherche d'un Produit");
            return null;
        }
    }

    @Override
    public List<ProduitsDto> getAllProduits() {
        logger.debug(" Obtenir tous les produits");
        try{
            List<Produits> produitsList = iProduitsRepository.findAll();
            logger.info("Nombre de Produits trouves: {}", produitsList.size());
            return produitsMapper.toProduitsDtoList(produitsList);
        } catch (Exception e) {

            logger.error("Erreur lors de la liste des produits: {}", e.getMessage());
            return null;
        }
    }
}
