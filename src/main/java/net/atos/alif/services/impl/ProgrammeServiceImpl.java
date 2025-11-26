package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ProgrammeDTO;
import net.atos.alif.dto.DeviseDTO;
import net.atos.alif.entities.ProgrammeEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ProgrammeMapper;
import net.atos.alif.mappers.DeviseMapper;
import net.atos.alif.repository.ProgrammeRepository;
import net.atos.alif.services.ProgrammeService;
import net.atos.alif.services.DeviseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ProgrammeService}
 */
@Slf4j
@Service
public class ProgrammeServiceImpl implements ProgrammeService {

    @Autowired
    private ProgrammeRepository programmeRepository;

    @Autowired
    private ProgrammeMapper programmeMapper;

    @Autowired
	private DeviseMapper deviseMapper;

    @Autowired
	private DeviseService deviseService;
	
    @Override
    public ProgrammeDTO createProgramme(ProgrammeDTO programmeDTO) throws Exception {
        
		// ProgrammeDTO object should not be null
		if (programmeDTO == null) {
			throw new Exception("Failed to create Programme : provided ProgrammeDTO is null !");
		} else {
            ProgrammeEntity programmeEntity = programmeMapper.toEntity(programmeDTO);

			// Control the object's fields
			checkFields(programmeDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key DeviseEntity
			Long deviseId = programmeDTO.getDeviseId();
			DeviseDTO deviseDTO = deviseService.findDeviseById(deviseId);
			if (deviseDTO != null) {
				programmeEntity.setDeviseEntity(deviseMapper.toEntity(deviseDTO));
			} else {
				throw new Exception(String.format("Failed to create ProgrammeEntity : Devise with id %d not found !", deviseId));
			}
			
			// Start user code
			
			// End user code

            ProgrammeEntity createdProgrammeEntity = programmeRepository.save(programmeEntity);
            log.info("save() - Programme with id {} created successfully", createdProgrammeEntity.getId());

			// Start user code
			
			// End user code

            return programmeMapper.fromEntity(createdProgrammeEntity);
        }
    }

    @Override
    public ProgrammeDTO findProgrammeById(Long id) {
		if (id != null) {
			Optional<ProgrammeEntity> optionalProgrammeEntity = programmeRepository.findById(id);
			if (optionalProgrammeEntity.isPresent()) {
				return programmeMapper.fromEntity(optionalProgrammeEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<ProgrammeDTO> findAllProgrammes() {
        List<ProgrammeEntity> programmeEntityList = programmeRepository.findAll();
        List<ProgrammeDTO> ProgrammeDTOList = programmeEntityList
                .stream()
                .map(programmeMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} programmeEntityList found", ProgrammeDTOList.size());
        return ProgrammeDTOList;
    }

    @Override
    public ProgrammeDTO updateProgramme(ProgrammeDTO programmeDTO) throws Exception {

		// ProgrammeDTO object should not be null
		if (programmeDTO == null) {
			throw new Exception("Failed to update Programme : provided ProgrammeDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(programmeDTO);

            Long programmeDTOId = programmeDTO.getId();
            ProgrammeEntity programmeEntity = programmeRepository.findById(programmeDTOId).orElse(null);

            if (programmeEntity == null) {
				throw new Exception(String.format("Failed to update Programme : Programme with id %d not found !", programmeDTOId));
			} else {
				
				// Copy attributes
				programmeEntity.setId(programmeDTO.getId());
				programmeEntity.setTitre(programmeDTO.getTitre());
				programmeEntity.setDescription(programmeDTO.getDescription());
				programmeEntity.setFraisInscription(programmeDTO.getFraisInscription());
				programmeEntity.setDuree(programmeDTO.getDuree());
				programmeEntity.setUniteDuree(programmeDTO.getUniteDuree());
				programmeEntity.setCommentaireDuree(programmeDTO.getCommentaireDuree());
				programmeEntity.setNombreSeance(programmeDTO.getNombreSeance());
				programmeEntity.setDureeSeance(programmeDTO.getDureeSeance());
				programmeEntity.setCommentaireDureeSeance(programmeDTO.getCommentaireDureeSeance());
				programmeEntity.setDateSuppression(programmeDTO.getDateSuppression());
				//programmeEntity.setNiveauList(programmeDTO.getNiveauList());
				//programmeEntity.setObjectifList(programmeDTO.getObjectifList());
				//programmeEntity.setSupportList(programmeDTO.getSupportList());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key DeviseEntity
				Long deviseId = programmeDTO.getDeviseId();
				DeviseDTO deviseDTO = deviseService.findDeviseById(deviseId);
				if (deviseDTO != null) {
					programmeEntity.setDeviseEntity(deviseMapper.toEntity(deviseDTO));
				} else {
					throw new Exception(String.format("Failed to update ProgrammeEntity : Devise with id %d not found !", deviseId));
				}

				// Start user code
				
				// End user code
                
                ProgrammeEntity updatedProgrammeEntity = programmeRepository.save(programmeEntity);
                log.info("update() - ProgrammeEntity with id {} updated successfully", updatedProgrammeEntity.getId());

				// Start user code
				
				// End user code

                return programmeMapper.fromEntity(updatedProgrammeEntity);
            }
        }
    }

    @Override
    public void deleteProgramme(Long id) {
        if (id != null) {
            ProgrammeEntity programmeEntity = programmeRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Programme with id " + id + " not found"));
            programmeRepository.delete(programmeEntity);
            log.info("delete() - Programme with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Programme. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findProgrammeById(id) != null;
    }
	
	@Override
	public void checkFields(ProgrammeDTO programmeDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (programmeDTO.getId() == null) {
			throw new Exception("Attribute Id of programmeDTO should not be null !");
		}

		// Check Titre
		if (programmeDTO.getTitre() == null) {
			throw new Exception("Attribute Titre of programmeDTO should not be null !");
		}

		// Check FraisInscription
		if (programmeDTO.getFraisInscription() == null) {
			throw new Exception("Attribute FraisInscription of programmeDTO should not be null !");
		}

		// Check NombreSeance
		if (programmeDTO.getNombreSeance() == null) {
			throw new Exception("Attribute NombreSeance of programmeDTO should not be null !");
		}

		// Check DureeSeance
		if (programmeDTO.getDureeSeance() == null) {
			throw new Exception("Attribute DureeSeance of programmeDTO should not be null !");
		}

		// Check deviseId
		if (programmeDTO.getDeviseId() == null) {
			throw new Exception("Attribute deviseId of programmeDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
