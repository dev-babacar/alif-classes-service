package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.DeviseDTO;
import net.atos.alif.dto.PaysDTO;
import net.atos.alif.entities.DeviseEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.DeviseMapper;
import net.atos.alif.mappers.PaysMapper;
import net.atos.alif.repository.DeviseRepository;
import net.atos.alif.services.DeviseService;
import net.atos.alif.services.PaysService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link DeviseService}
 */
@Slf4j
@Service
public class DeviseServiceImpl implements DeviseService {

    @Autowired
    private DeviseRepository deviseRepository;

    @Autowired
    private DeviseMapper deviseMapper;

    @Autowired
	private PaysMapper paysMapper;

    @Autowired
	private PaysService paysService;
	
    @Override
    public DeviseDTO createDevise(DeviseDTO deviseDTO) throws Exception {
        
		// DeviseDTO object should not be null
		if (deviseDTO == null) {
			throw new Exception("Failed to create Devise : provided DeviseDTO is null !");
		} else {
            DeviseEntity deviseEntity = deviseMapper.toEntity(deviseDTO);

			// Control the object's fields
			checkFields(deviseDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key PaysEntity
			Long paysId = deviseDTO.getPaysId();
			PaysDTO paysDTO = paysService.findPaysById(paysId);
			if (paysDTO != null) {
				deviseEntity.setPaysEntity(paysMapper.toEntity(paysDTO));
			} else {
				throw new Exception(String.format("Failed to create DeviseEntity : Pays with id %d not found !", paysId));
			}
			
			// Start user code
			
			// End user code

            DeviseEntity createdDeviseEntity = deviseRepository.save(deviseEntity);
            log.info("save() - Devise with id {} created successfully", createdDeviseEntity.getId());

			// Start user code
			
			// End user code

            return deviseMapper.fromEntity(createdDeviseEntity);
        }
    }

    @Override
    public DeviseDTO findDeviseById(Long id) {
		if (id != null) {
			Optional<DeviseEntity> optionalDeviseEntity = deviseRepository.findById(id);
			if (optionalDeviseEntity.isPresent()) {
				return deviseMapper.fromEntity(optionalDeviseEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<DeviseDTO> findAllDevises() {
        List<DeviseEntity> deviseEntityList = deviseRepository.findAll();
        List<DeviseDTO> DeviseDTOList = deviseEntityList
                .stream()
                .map(deviseMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} deviseEntityList found", DeviseDTOList.size());
        return DeviseDTOList;
    }

    @Override
    public DeviseDTO updateDevise(DeviseDTO deviseDTO) throws Exception {

		// DeviseDTO object should not be null
		if (deviseDTO == null) {
			throw new Exception("Failed to update Devise : provided DeviseDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(deviseDTO);

            Long deviseDTOId = deviseDTO.getId();
            DeviseEntity deviseEntity = deviseRepository.findById(deviseDTOId).orElse(null);

            if (deviseEntity == null) {
				throw new Exception(String.format("Failed to update Devise : Devise with id %d not found !", deviseDTOId));
			} else {
				
				// Copy attributes
				deviseEntity.setId(deviseDTO.getId());
				deviseEntity.setCode(deviseDTO.getCode());
				deviseEntity.setLibelle(deviseDTO.getLibelle());
				deviseEntity.setDateSuppression(deviseDTO.getDateSuppression());
				//deviseEntity.setNiveauList(deviseDTO.getNiveauList());
				//deviseEntity.setProgrammeList(deviseDTO.getProgrammeList());
				//deviseEntity.setSupportList(deviseDTO.getSupportList());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key PaysEntity
				Long paysId = deviseDTO.getPaysId();
				PaysDTO paysDTO = paysService.findPaysById(paysId);
				if (paysDTO != null) {
					deviseEntity.setPaysEntity(paysMapper.toEntity(paysDTO));
				} else {
					throw new Exception(String.format("Failed to update DeviseEntity : Pays with id %d not found !", paysId));
				}

				// Start user code
				
				// End user code
                
                DeviseEntity updatedDeviseEntity = deviseRepository.save(deviseEntity);
                log.info("update() - DeviseEntity with id {} updated successfully", updatedDeviseEntity.getId());

				// Start user code
				
				// End user code

                return deviseMapper.fromEntity(updatedDeviseEntity);
            }
        }
    }

    @Override
    public void deleteDevise(Long id) {
        if (id != null) {
            DeviseEntity deviseEntity = deviseRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Devise with id " + id + " not found"));
            deviseRepository.delete(deviseEntity);
            log.info("delete() - Devise with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Devise. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findDeviseById(id) != null;
    }
	
	@Override
	public void checkFields(DeviseDTO deviseDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (deviseDTO.getId() == null) {
			throw new Exception("Attribute Id of deviseDTO should not be null !");
		}

		// Check Code
		if (deviseDTO.getCode() == null) {
			throw new Exception("Attribute Code of deviseDTO should not be null !");
		}

		// Check Libelle
		if (deviseDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of deviseDTO should not be null !");
		}

		// Check paysId
		if (deviseDTO.getPaysId() == null) {
			throw new Exception("Attribute paysId of deviseDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
