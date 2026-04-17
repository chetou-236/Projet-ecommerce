package com.groupe.isi.ecommercemaven.services;

import com.groupe.isi.ecommercemaven.dao.AchatsRepository;
import com.groupe.isi.ecommercemaven.dao.IAchatsRepository;
import com.groupe.isi.ecommercemaven.dto.AchatsDto;
import com.groupe.isi.ecommercemaven.entities.Achats;
import com.groupe.isi.ecommercemaven.mappers.AchatsMapper;
import com.groupe.isi.ecommercemaven.services.interfaces.IAchatsService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class AchatsService  implements IAchatsService {

    private static final Logger logger = LoggerFactory.getLogger(AchatsService.class);
    private final AchatsMapper achatsMapper = new AchatsMapper();
    private final IAchatsRepository iAchatsRepository= new AchatsRepository();

    @Override
    public AchatsDto createAchats(AchatsDto achatsDto) {
        logger.debug("AchatsService: Effectuer un achats");
        try{
            Achats entity = achatsMapper.toAchatsEntity(achatsDto);
            boolean isCreated = iAchatsRepository.create(entity);
            if(isCreated){
                AchatsDto savedDto = achatsMapper.toAchatsDto(entity);
                logger.info("Achats effectuer avec succes:{}",savedDto);
                return achatsMapper.toAchatsDto(entity);
            } else {
                logger.error("Echec lors de la creation:{}",achatsDto);
                return null;
            }
        } catch (Exception e) {

            logger.error("Echec d'un achat lors de la creation:{}",e.getMessage());
            return null;
        }
    }

    @Override
    public AchatsDto updateAchats(AchatsDto achatsDto) {
        logger.debug("AchatsService :  Mise a jour d'un  Achats");

        try{
            boolean isUpdated = iAchatsRepository.update(achatsMapper.toAchatsEntity(achatsDto));
            if(isUpdated){
                logger.info("mise a jour d'un Achats avec succes :{}", achatsDto);
                return achatsDto;
            } else {
                logger.error("Echec de la mise a jour de l'Achats:{}", achatsDto);
                return null;
            }
        } catch (Exception e) {
            logger.error("Erreur lors mise a jour de l'Achats:{}", e.getMessage());
            return null;
        }
    }

    @Override
    public boolean deleteAchats(Long id) {
        logger.debug("  Faire la suppression d'un Achats");
        try {
            Achats achats = iAchatsRepository.findById(id);
            if(achats!=null){
                boolean isDeleted = iAchatsRepository.deleteById(id);
                if(isDeleted){
                    logger.info("Achats supprime avec succes :{}", id);
                    return true;
                } else {
                    logger.error("Erreur lors de la suppression d'un Achats:{}", id);
                    return false;
                }

            } else {
                logger.error("Aucun Achat trouve avec l'ID: {}", id);
                return false;
            }
        } catch (Exception e) {

            logger.error("Erreur lors de la suppression d'un Achats:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public AchatsDto findAchatsById(Long id) {
        logger.debug(" Recherche d'un Achats par son ID");
        try {
            Achats achat = iAchatsRepository.findById(id);
            if(achat!=null){
                AchatsDto achatsDto = achatsMapper.toAchatsDto(achat);
                logger.info("Achats avec succes :{}", achat);
                return achatsDto;
            } else {
                logger.info("Aucun Achat trouve avec l'ID: {}", id);
                return null;
            }
        } catch (Exception e) {

            logger.error("Erreur lors de la recherche d'un Achat:{}", e.getMessage());
            return null;
        }
    }

    @Override
    public List<AchatsDto> getAllAchats() {
        logger.debug(" Obtenir tous les Achats");
        try {
            List<Achats> achatsList = iAchatsRepository.findAll();
            List<AchatsDto> achatsDtoList = achatsMapper.toAchatsDtoList(achatsList);
            logger.info(" Nombre d'achats trouve :{}", achatsList);
            return achatsDtoList;
        } catch (Exception e) {

            logger.error("Erreur lors de la liste des Achats:{}", e.getMessage());
            return List.of();
        }

    }
}


