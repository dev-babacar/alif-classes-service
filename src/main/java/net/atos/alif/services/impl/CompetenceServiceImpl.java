package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.CompetenceDTO;

import net.atos.alif.entities.CompetenceEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.CompetenceMapper;

import net.atos.alif.repository.CompetenceRepository;
import net.atos.alif.services.CompetenceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link CompetenceService}
 */
@Slf4j
@Service
public class CompetenceServiceImpl implements CompetenceService {

    @Autowired
    private CompetenceRepository competenceRepository;

    @Autowired
    private CompetenceMapper competenceMapper;

    @Override
    public CompetenceDTO createCompetence(CompetenceDTO competenceDTO) throws Exception {
        
		// CompetenceDTO object should not be null
		if (competenceDTO == null) {
			throw new Exception("Failed to create Competence : provided CompetenceDTO is null !");
		} else {
            CompetenceEntity competenceEntity = competenceMapper.toEntity(competenceDTO);

			// Control the object's fields
			checkFields(competenceDTO);
			
			// Start user code
			
			// End user code

            CompetenceEntity createdCompetenceEntity = competenceRepository.save(competenceEntity);
            log.info("save() - Competence with id {} created successfully", createdCompetenceEntity.getId());

			// Start user code
			
			// End user code

            return competenceMapper.fromEntity(createdCompetenceEntity);
        }
    }

    @Override
    public CompetenceDTO findCompetenceById(Long id) {
		if (id != null) {
			Optional<CompetenceEntity> optionalCompetenceEntity = competenceRepository.findById(id);
			if (optionalCompetenceEntity.isPresent()) {
				return competenceMapper.fromEntity(optionalCompetenceEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<CompetenceDTO> findAllCompetences() {
        List<CompetenceEntity> competenceEntityList = competenceRepository.findAll();
        List<CompetenceDTO> CompetenceDTOList = competenceEntityList
                .stream()
                .map(competenceMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} competenceEntityList found", CompetenceDTOList.size());
        return CompetenceDTOList;
    }

    @Override
    public CompetenceDTO updateCompetence(CompetenceDTO competenceDTO) throws Exception {

		// CompetenceDTO object should not be null
		if (competenceDTO == null) {
			throw new Exception("Failed to update Competence : provided CompetenceDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(competenceDTO);

            Long competenceDTOId = competenceDTO.getId();
            CompetenceEntity competenceEntity = competenceRepository.findById(competenceDTOId).orElse(null);

            if (competenceEntity == null) {
				throw new Exception(String.format("Failed to update Competence : Competence with id %d not found !", competenceDTOId));
			} else {
				
				// Copy attributes
				competenceEntity.setId(competenceDTO.getId());
				competenceEntity.setLibelle(competenceDTO.getLibelle());
				competenceEntity.setNiveau(competenceDTO.getNiveau());
				competenceEntity.setDateSuppression(competenceDTO.getDateSuppression());
				//competenceEntity.setCompetencePersonneList(competenceDTO.getCompetencePersonneList());

				
				// Start user code
				
				// End user code
                
                CompetenceEntity updatedCompetenceEntity = competenceRepository.save(competenceEntity);
                log.info("update() - CompetenceEntity with id {} updated successfully", updatedCompetenceEntity.getId());

				// Start user code
				
				// End user code

                return competenceMapper.fromEntity(updatedCompetenceEntity);
            }
        }
    }

    @Override
    public void deleteCompetence(Long id) {
        if (id != null) {
            CompetenceEntity competenceEntity = competenceRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Competence with id " + id + " not found"));
            competenceRepository.delete(competenceEntity);
            log.info("delete() - Competence with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Competence. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findCompetenceById(id) != null;
    }
	
	@Override
	public void checkFields(CompetenceDTO competenceDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (competenceDTO.getId() == null) {
			throw new Exception("Attribute Id of competenceDTO should not be null !");
		}

		// Check Libelle
		if (competenceDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of competenceDTO should not be null !");
		}

		// Check Niveau
		if (competenceDTO.getNiveau() == null) {
			throw new Exception("Attribute Niveau of competenceDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
