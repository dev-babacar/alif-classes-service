package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ObjectifDTO;
import net.atos.alif.dto.ProgrammeDTO;
import net.atos.alif.entities.ObjectifEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ObjectifMapper;
import net.atos.alif.mappers.ProgrammeMapper;
import net.atos.alif.repository.ObjectifRepository;
import net.atos.alif.services.ObjectifService;
import net.atos.alif.services.ProgrammeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ObjectifService}
 */
@Slf4j
@Service
public class ObjectifServiceImpl implements ObjectifService {

    @Autowired
    private ObjectifRepository objectifRepository;

    @Autowired
    private ObjectifMapper objectifMapper;

    @Autowired
	private ProgrammeMapper programmeMapper;

    @Autowired
	private ProgrammeService programmeService;
	
    @Override
    public ObjectifDTO createObjectif(ObjectifDTO objectifDTO) throws Exception {
        
		// ObjectifDTO object should not be null
		if (objectifDTO == null) {
			throw new Exception("Failed to create Objectif : provided ObjectifDTO is null !");
		} else {
            ObjectifEntity objectifEntity = objectifMapper.toEntity(objectifDTO);

			// Control the object's fields
			checkFields(objectifDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ProgrammeEntity
			Long programmeId = objectifDTO.getProgrammeId();
			ProgrammeDTO programmeDTO = programmeService.findProgrammeById(programmeId);
			if (programmeDTO != null) {
				objectifEntity.setProgrammeEntity(programmeMapper.toEntity(programmeDTO));
			} else {
				throw new Exception(String.format("Failed to create ObjectifEntity : Programme with id %d not found !", programmeId));
			}
			
			// Start user code
			
			// End user code

            ObjectifEntity createdObjectifEntity = objectifRepository.save(objectifEntity);
            log.info("save() - Objectif with id {} created successfully", createdObjectifEntity.getId());

			// Start user code
			
			// End user code

            return objectifMapper.fromEntity(createdObjectifEntity);
        }
    }

    @Override
    public ObjectifDTO findObjectifById(Long id) {
		if (id != null) {
			Optional<ObjectifEntity> optionalObjectifEntity = objectifRepository.findById(id);
			if (optionalObjectifEntity.isPresent()) {
				return objectifMapper.fromEntity(optionalObjectifEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<ObjectifDTO> findAllObjectifs() {
        List<ObjectifEntity> objectifEntityList = objectifRepository.findAll();
        List<ObjectifDTO> ObjectifDTOList = objectifEntityList
                .stream()
                .map(objectifMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} objectifEntityList found", ObjectifDTOList.size());
        return ObjectifDTOList;
    }

    @Override
    public ObjectifDTO updateObjectif(ObjectifDTO objectifDTO) throws Exception {

		// ObjectifDTO object should not be null
		if (objectifDTO == null) {
			throw new Exception("Failed to update Objectif : provided ObjectifDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(objectifDTO);

            Long objectifDTOId = objectifDTO.getId();
            ObjectifEntity objectifEntity = objectifRepository.findById(objectifDTOId).orElse(null);

            if (objectifEntity == null) {
				throw new Exception(String.format("Failed to update Objectif : Objectif with id %d not found !", objectifDTOId));
			} else {
				
				// Copy attributes
				objectifEntity.setId(objectifDTO.getId());
				objectifEntity.setLibelle(objectifDTO.getLibelle());
				objectifEntity.setDateSuppression(objectifDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ProgrammeEntity
				Long programmeId = objectifDTO.getProgrammeId();
				ProgrammeDTO programmeDTO = programmeService.findProgrammeById(programmeId);
				if (programmeDTO != null) {
					objectifEntity.setProgrammeEntity(programmeMapper.toEntity(programmeDTO));
				} else {
					throw new Exception(String.format("Failed to update ObjectifEntity : Programme with id %d not found !", programmeId));
				}

				// Start user code
				
				// End user code
                
                ObjectifEntity updatedObjectifEntity = objectifRepository.save(objectifEntity);
                log.info("update() - ObjectifEntity with id {} updated successfully", updatedObjectifEntity.getId());

				// Start user code
				
				// End user code

                return objectifMapper.fromEntity(updatedObjectifEntity);
            }
        }
    }

    @Override
    public void deleteObjectif(Long id) {
        if (id != null) {
            ObjectifEntity objectifEntity = objectifRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Objectif with id " + id + " not found"));
            objectifRepository.delete(objectifEntity);
            log.info("delete() - Objectif with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Objectif. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findObjectifById(id) != null;
    }
	
	@Override
	public void checkFields(ObjectifDTO objectifDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (objectifDTO.getId() == null) {
			throw new Exception("Attribute Id of objectifDTO should not be null !");
		}

		// Check Libelle
		if (objectifDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of objectifDTO should not be null !");
		}

		// Check programmeId
		if (objectifDTO.getProgrammeId() == null) {
			throw new Exception("Attribute programmeId of objectifDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
