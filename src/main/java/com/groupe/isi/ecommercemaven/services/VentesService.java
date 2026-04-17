package com.groupe.isi.ecommercemaven.services;

import com.groupe.isi.ecommercemaven.dao.IVentesRepository;
import com.groupe.isi.ecommercemaven.dto.VentesDto;
import com.groupe.isi.ecommercemaven.entities.Ventes;
import com.groupe.isi.ecommercemaven.mappers.ProduitsMapper;
import com.groupe.isi.ecommercemaven.mappers.VentesMapper;
import com.groupe.isi.ecommercemaven.services.interfaces.IVentesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.groupe.isi.ecommercemaven.dao.VentesRepository;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class VentesService implements IVentesService {

    private static final Logger logger = LoggerFactory.getLogger(VentesService.class);

    private final VentesMapper ventesMapper = new VentesMapper(new ProduitsMapper());
    private final IVentesRepository iVentesRepository = new VentesRepository();

    @Override
    public VentesDto createVentes(VentesDto ventesDto) {
        logger.debug("Creation d'une vente");
        try {
            Ventes entity = ventesMapper.toVentesEntity(ventesDto);
            boolean isCreated = iVentesRepository.create(entity);
            if (isCreated) {
                logger.info("Vente creee avec succes: {}", ventesDto);
                return ventesMapper.toVentesDto(entity);
            }
            logger.error("Vente non creee avec succes: {}", ventesDto);
            return null;

        } catch (Exception e) {

            logger.error("Erreur lors de la creation de la vente : {}", e.getMessage());
            return null;
        }
    }

    @Override
    public VentesDto updateVentes(VentesDto ventesDto) {
        logger.debug("Mise a jour d'une vente");
        try {
            boolean isUpdate = iVentesRepository.update(ventesMapper.toVentesEntity(ventesDto));
            if (isUpdate) {
                logger.info("Vente mise a jour avec succes: {}", ventesDto);
                return ventesDto;
            } else {
                logger.warn("Echec de la mise a jour de la vente: {}", ventesDto);
                return null;
            }
        } catch (Exception e) {
            logger.error("Erreur lors de la mise a jour de la vente : {}", e.getMessage());
            return null;
        }
    }

    @Override
    public boolean deleteVentes(Long id) {
        logger.debug("Suppression  d'une vente");
        try {
            boolean isDeleted = iVentesRepository.deleteById(id);
            if (isDeleted) {
                logger.info("Vente supprime avec succes: {}", id);
                return true;
            } else {
                logger.error("Vente non supprime avec succes: {}", id);
                return false;
            }
        } catch (RuntimeException e) {

            logger.error("Erreur lors de la suppression de la vente : {}", e.getMessage());
            return false;
        }
    }

    @Override
    public VentesDto findVentesById(Long id) {
        logger.debug("Trouver  d'une vente par ID");
        try {
            Ventes vente = iVentesRepository.findById(id);
            if (vente != null) {
                VentesDto ventesDto = ventesMapper.toVentesDto(vente);
                logger.error("Vente trouve:{}", ventesDto);
                return ventesDto;
            } else {
                logger.warn(" Aucune vente trouve  avec  ID={}", id);
                return null;
            }
        } catch (RuntimeException e) {
            logger.error("Erreur lors de la recherche de la vente : {}", e.getMessage());
            return null;
        }
    }

    @Override
    public List<VentesDto> getAllVentes() {
        logger.debug("Recuperer tous les ventes");
        try {
            List<Ventes> ventesList = iVentesRepository.findAll();
            List<VentesDto> ventesDtoList = ventesMapper.toVentesDtoList(ventesList);
            logger.info("Nombre de ventes recuperees:{}", ventesDtoList.size());
            return ventesDtoList;
        } catch (RuntimeException e) {

            logger.info("Erreur lors de la recuperation de la vente : {}", e.getMessage());
            return null;
        }
    }
}