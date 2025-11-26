package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.SupportDTO;
import net.atos.alif.dto.DeviseDTO;
import net.atos.alif.dto.ProgrammeDTO;
import net.atos.alif.entities.SupportEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.SupportMapper;
import net.atos.alif.mappers.DeviseMapper;
import net.atos.alif.mappers.ProgrammeMapper;
import net.atos.alif.repository.SupportRepository;
import net.atos.alif.services.SupportService;
import net.atos.alif.services.DeviseService;
import net.atos.alif.services.ProgrammeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link SupportService}
 */
@Slf4j
@Service
public class SupportServiceImpl implements SupportService {

    @Autowired
    private SupportRepository supportRepository;

    @Autowired
    private SupportMapper supportMapper;

    @Autowired
	private DeviseMapper deviseMapper;

	@Autowired
	private ProgrammeMapper programmeMapper;

    @Autowired
	private DeviseService deviseService;

	@Autowired
	private ProgrammeService programmeService;
	
    @Override
    public SupportDTO createSupport(SupportDTO supportDTO) throws Exception {
        
		// SupportDTO object should not be null
		if (supportDTO == null) {
			throw new Exception("Failed to create Support : provided SupportDTO is null !");
		} else {
            SupportEntity supportEntity = supportMapper.toEntity(supportDTO);

			// Control the object's fields
			checkFields(supportDTO);
			
			// From template : service-impl-control-non-feign-client-01-template-java.tpl
			// Set optional foreign key DeviseEntity
			DeviseDTO deviseDTO = deviseService.findDeviseById(supportDTO.getDeviseId());
			if (deviseDTO != null) {
				supportEntity.setDeviseEntity(deviseMapper.toEntity(deviseDTO));
			}

			// From template : service-impl-control-non-feign-client-01-template-java.tpl
			// Set optional foreign key ProgrammeEntity
			ProgrammeDTO programmeDTO = programmeService.findProgrammeById(supportDTO.getProgrammeId());
			if (programmeDTO != null) {
				supportEntity.setProgrammeEntity(programmeMapper.toEntity(programmeDTO));
			}
			
			// Start user code
			
			// End user code

            SupportEntity createdSupportEntity = supportRepository.save(supportEntity);
            log.info("save() - Support with id {} created successfully", createdSupportEntity.getId());

			// Start user code
			
			// End user code

            return supportMapper.fromEntity(createdSupportEntity);
        }
    }

    @Override
    public SupportDTO findSupportById(Long id) {
		if (id != null) {
			Optional<SupportEntity> optionalSupportEntity = supportRepository.findById(id);
			if (optionalSupportEntity.isPresent()) {
				return supportMapper.fromEntity(optionalSupportEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<SupportDTO> findAllSupports() {
        List<SupportEntity> supportEntityList = supportRepository.findAll();
        List<SupportDTO> SupportDTOList = supportEntityList
                .stream()
                .map(supportMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} supportEntityList found", SupportDTOList.size());
        return SupportDTOList;
    }

    @Override
    public SupportDTO updateSupport(SupportDTO supportDTO) throws Exception {

		// SupportDTO object should not be null
		if (supportDTO == null) {
			throw new Exception("Failed to update Support : provided SupportDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(supportDTO);

            Long supportDTOId = supportDTO.getId();
            SupportEntity supportEntity = supportRepository.findById(supportDTOId).orElse(null);

            if (supportEntity == null) {
				throw new Exception(String.format("Failed to update Support : Support with id %d not found !", supportDTOId));
			} else {
				
				// Copy attributes
				supportEntity.setId(supportDTO.getId());
				supportEntity.setLibelle(supportDTO.getLibelle());
				supportEntity.setPrix(supportDTO.getPrix());
				supportEntity.setQuantiteEnStock(supportDTO.getQuantiteEnStock());
				supportEntity.setDateSuppression(supportDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-01-template-java.tpl
				// Set optional foreign key DeviseEntity
				DeviseDTO deviseDTO = deviseService.findDeviseById(supportDTO.getDeviseId());
				if (deviseDTO != null) {
					supportEntity.setDeviseEntity(deviseMapper.toEntity(deviseDTO));
				}

				// From template : service-impl-control-non-feign-client-01-template-java.tpl
				// Set optional foreign key ProgrammeEntity
				ProgrammeDTO programmeDTO = programmeService.findProgrammeById(supportDTO.getProgrammeId());
				if (programmeDTO != null) {
					supportEntity.setProgrammeEntity(programmeMapper.toEntity(programmeDTO));
				}

				// Start user code
				
				// End user code
                
                SupportEntity updatedSupportEntity = supportRepository.save(supportEntity);
                log.info("update() - SupportEntity with id {} updated successfully", updatedSupportEntity.getId());

				// Start user code
				
				// End user code

                return supportMapper.fromEntity(updatedSupportEntity);
            }
        }
    }

    @Override
    public void deleteSupport(Long id) {
        if (id != null) {
            SupportEntity supportEntity = supportRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Support with id " + id + " not found"));
            supportRepository.delete(supportEntity);
            log.info("delete() - Support with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Support. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findSupportById(id) != null;
    }
	
	@Override
	public void checkFields(SupportDTO supportDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (supportDTO.getId() == null) {
			throw new Exception("Attribute Id of supportDTO should not be null !");
		}

		// Check Libelle
		if (supportDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of supportDTO should not be null !");
		}

		// Check Prix
		if (supportDTO.getPrix() == null) {
			throw new Exception("Attribute Prix of supportDTO should not be null !");
		}

		// Check QuantiteEnStock
		if (supportDTO.getQuantiteEnStock() == null) {
			throw new Exception("Attribute QuantiteEnStock of supportDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
