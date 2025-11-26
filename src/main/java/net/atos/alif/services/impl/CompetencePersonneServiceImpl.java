package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.CompetencePersonneDTO;
import net.atos.alif.dto.PersonneDTO;
import net.atos.alif.dto.CompetenceDTO;
import net.atos.alif.entities.CompetencePersonneEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.CompetencePersonneMapper;
import net.atos.alif.mappers.PersonneMapper;
import net.atos.alif.mappers.CompetenceMapper;
import net.atos.alif.repository.CompetencePersonneRepository;
import net.atos.alif.services.CompetencePersonneService;
import net.atos.alif.services.PersonneService;
import net.atos.alif.services.CompetenceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link CompetencePersonneService}
 */
@Slf4j
@Service
public class CompetencePersonneServiceImpl implements CompetencePersonneService {

    @Autowired
    private CompetencePersonneRepository competencePersonneRepository;

    @Autowired
    private CompetencePersonneMapper competencePersonneMapper;

    @Autowired
	private PersonneMapper personneMapper;

	@Autowired
	private CompetenceMapper competenceMapper;

    @Autowired
	private PersonneService personneService;

	@Autowired
	private CompetenceService competenceService;
	
    @Override
    public CompetencePersonneDTO createCompetencePersonne(CompetencePersonneDTO competencePersonneDTO) throws Exception {
        
		// CompetencePersonneDTO object should not be null
		if (competencePersonneDTO == null) {
			throw new Exception("Failed to create CompetencePersonne : provided CompetencePersonneDTO is null !");
		} else {
            CompetencePersonneEntity competencePersonneEntity = competencePersonneMapper.toEntity(competencePersonneDTO);

			// Control the object's fields
			checkFields(competencePersonneDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key PersonneEntity
			Long personneId = competencePersonneDTO.getPersonneId();
			PersonneDTO personneDTO = personneService.findPersonneById(personneId);
			if (personneDTO != null) {
				competencePersonneEntity.setPersonneEntity(personneMapper.toEntity(personneDTO));
			} else {
				throw new Exception(String.format("Failed to create CompetencePersonneEntity : Personne with id %d not found !", personneId));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key CompetenceEntity
			Long competenceId = competencePersonneDTO.getCompetenceId();
			CompetenceDTO competenceDTO = competenceService.findCompetenceById(competenceId);
			if (competenceDTO != null) {
				competencePersonneEntity.setCompetenceEntity(competenceMapper.toEntity(competenceDTO));
			} else {
				throw new Exception(String.format("Failed to create CompetencePersonneEntity : Competence with id %d not found !", competenceId));
			}
			
			// Start user code
			
			// End user code

            CompetencePersonneEntity createdCompetencePersonneEntity = competencePersonneRepository.save(competencePersonneEntity);
            log.info("save() - CompetencePersonne with id {} created successfully", createdCompetencePersonneEntity.getId());

			// Start user code
			
			// End user code

            return competencePersonneMapper.fromEntity(createdCompetencePersonneEntity);
        }
    }

    @Override
    public CompetencePersonneDTO findCompetencePersonneById(Long id) {
		if (id != null) {
			Optional<CompetencePersonneEntity> optionalCompetencePersonneEntity = competencePersonneRepository.findById(id);
			if (optionalCompetencePersonneEntity.isPresent()) {
				return competencePersonneMapper.fromEntity(optionalCompetencePersonneEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<CompetencePersonneDTO> findAllCompetencePersonnes() {
        List<CompetencePersonneEntity> competencePersonneEntityList = competencePersonneRepository.findAll();
        List<CompetencePersonneDTO> CompetencePersonneDTOList = competencePersonneEntityList
                .stream()
                .map(competencePersonneMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} competencePersonneEntityList found", CompetencePersonneDTOList.size());
        return CompetencePersonneDTOList;
    }

    @Override
    public CompetencePersonneDTO updateCompetencePersonne(CompetencePersonneDTO competencePersonneDTO) throws Exception {

		// CompetencePersonneDTO object should not be null
		if (competencePersonneDTO == null) {
			throw new Exception("Failed to update CompetencePersonne : provided CompetencePersonneDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(competencePersonneDTO);

            Long competencePersonneDTOId = competencePersonneDTO.getId();
            CompetencePersonneEntity competencePersonneEntity = competencePersonneRepository.findById(competencePersonneDTOId).orElse(null);

            if (competencePersonneEntity == null) {
				throw new Exception(String.format("Failed to update CompetencePersonne : CompetencePersonne with id %d not found !", competencePersonneDTOId));
			} else {
				
				// Copy attributes
				competencePersonneEntity.setId(competencePersonneDTO.getId());
				competencePersonneEntity.setDateSuppression(competencePersonneDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key PersonneEntity
				Long personneId = competencePersonneDTO.getPersonneId();
				PersonneDTO personneDTO = personneService.findPersonneById(personneId);
				if (personneDTO != null) {
					competencePersonneEntity.setPersonneEntity(personneMapper.toEntity(personneDTO));
				} else {
					throw new Exception(String.format("Failed to update CompetencePersonneEntity : Personne with id %d not found !", personneId));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key CompetenceEntity
				Long competenceId = competencePersonneDTO.getCompetenceId();
				CompetenceDTO competenceDTO = competenceService.findCompetenceById(competenceId);
				if (competenceDTO != null) {
					competencePersonneEntity.setCompetenceEntity(competenceMapper.toEntity(competenceDTO));
				} else {
					throw new Exception(String.format("Failed to update CompetencePersonneEntity : Competence with id %d not found !", competenceId));
				}

				// Start user code
				
				// End user code
                
                CompetencePersonneEntity updatedCompetencePersonneEntity = competencePersonneRepository.save(competencePersonneEntity);
                log.info("update() - CompetencePersonneEntity with id {} updated successfully", updatedCompetencePersonneEntity.getId());

				// Start user code
				
				// End user code

                return competencePersonneMapper.fromEntity(updatedCompetencePersonneEntity);
            }
        }
    }

    @Override
    public void deleteCompetencePersonne(Long id) {
        if (id != null) {
            CompetencePersonneEntity competencePersonneEntity = competencePersonneRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("CompetencePersonne with id " + id + " not found"));
            competencePersonneRepository.delete(competencePersonneEntity);
            log.info("delete() - CompetencePersonne with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete CompetencePersonne. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findCompetencePersonneById(id) != null;
    }
	
	@Override
	public void checkFields(CompetencePersonneDTO competencePersonneDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (competencePersonneDTO.getId() == null) {
			throw new Exception("Attribute Id of competencePersonneDTO should not be null !");
		}

		// Check personneId
		if (competencePersonneDTO.getPersonneId() == null) {
			throw new Exception("Attribute personneId of competencePersonneDTO should not be null !");
		}

		// Check competenceId
		if (competencePersonneDTO.getCompetenceId() == null) {
			throw new Exception("Attribute competenceId of competencePersonneDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
