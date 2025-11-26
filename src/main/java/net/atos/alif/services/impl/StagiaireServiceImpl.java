package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.StagiaireDTO;

import net.atos.alif.entities.StagiaireEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.StagiaireMapper;

import net.atos.alif.repository.StagiaireRepository;
import net.atos.alif.services.StagiaireService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link StagiaireService}
 */
@Slf4j
@Service
public class StagiaireServiceImpl implements StagiaireService {

    @Autowired
    private StagiaireRepository stagiaireRepository;

    @Autowired
    private StagiaireMapper stagiaireMapper;

    @Override
    public StagiaireDTO createStagiaire(StagiaireDTO stagiaireDTO) throws Exception {
        
		// StagiaireDTO object should not be null
		if (stagiaireDTO == null) {
			throw new Exception("Failed to create Stagiaire : provided StagiaireDTO is null !");
		} else {
            StagiaireEntity stagiaireEntity = stagiaireMapper.toEntity(stagiaireDTO);

			// Control the object's fields
			checkFields(stagiaireDTO);
			
			// Start user code
			
			// End user code

            StagiaireEntity createdStagiaireEntity = stagiaireRepository.save(stagiaireEntity);
            log.info("save() - Stagiaire with id {} created successfully", createdStagiaireEntity.getId());

			// Start user code
			
			// End user code

            return stagiaireMapper.fromEntity(createdStagiaireEntity);
        }
    }

    @Override
    public StagiaireDTO findStagiaireById(Long id) {
		if (id != null) {
			Optional<StagiaireEntity> optionalStagiaireEntity = stagiaireRepository.findById(id);
			if (optionalStagiaireEntity.isPresent()) {
				return stagiaireMapper.fromEntity(optionalStagiaireEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<StagiaireDTO> findAllStagiaires() {
        List<StagiaireEntity> stagiaireEntityList = stagiaireRepository.findAll();
        List<StagiaireDTO> StagiaireDTOList = stagiaireEntityList
                .stream()
                .map(stagiaireMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} stagiaireEntityList found", StagiaireDTOList.size());
        return StagiaireDTOList;
    }

    @Override
    public StagiaireDTO updateStagiaire(StagiaireDTO stagiaireDTO) throws Exception {

		// StagiaireDTO object should not be null
		if (stagiaireDTO == null) {
			throw new Exception("Failed to update Stagiaire : provided StagiaireDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(stagiaireDTO);

            Long stagiaireDTOId = stagiaireDTO.getId();
            StagiaireEntity stagiaireEntity = stagiaireRepository.findById(stagiaireDTOId).orElse(null);

            if (stagiaireEntity == null) {
				throw new Exception(String.format("Failed to update Stagiaire : Stagiaire with id %d not found !", stagiaireDTOId));
			} else {
				
				// Copy attributes
				stagiaireEntity.setMatricule(stagiaireDTO.getMatricule());
				//stagiaireEntity.setFormateurList(stagiaireDTO.getFormateurList());
				//stagiaireEntity.setClasseList(stagiaireDTO.getClasseList());

				
				// Start user code
				
				// End user code
                
                StagiaireEntity updatedStagiaireEntity = stagiaireRepository.save(stagiaireEntity);
                log.info("update() - StagiaireEntity with id {} updated successfully", updatedStagiaireEntity.getId());

				// Start user code
				
				// End user code

                return stagiaireMapper.fromEntity(updatedStagiaireEntity);
            }
        }
    }

    @Override
    public void deleteStagiaire(Long id) {
        if (id != null) {
            StagiaireEntity stagiaireEntity = stagiaireRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Stagiaire with id " + id + " not found"));
            stagiaireRepository.delete(stagiaireEntity);
            log.info("delete() - Stagiaire with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Stagiaire. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findStagiaireById(id) != null;
    }
	
	@Override
	public void checkFields(StagiaireDTO stagiaireDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Matricule
		if (stagiaireDTO.getMatricule() == null) {
			throw new Exception("Attribute Matricule of stagiaireDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
