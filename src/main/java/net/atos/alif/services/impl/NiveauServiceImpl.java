package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.NiveauDTO;
import net.atos.alif.dto.DeviseDTO;
import net.atos.alif.dto.ProgrammeDTO;
import net.atos.alif.entities.NiveauEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.NiveauMapper;
import net.atos.alif.mappers.DeviseMapper;
import net.atos.alif.mappers.ProgrammeMapper;
import net.atos.alif.repository.NiveauRepository;
import net.atos.alif.services.NiveauService;
import net.atos.alif.services.DeviseService;
import net.atos.alif.services.ProgrammeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link NiveauService}
 */
@Slf4j
@Service
public class NiveauServiceImpl implements NiveauService {

    @Autowired
    private NiveauRepository niveauRepository;

    @Autowired
    private NiveauMapper niveauMapper;

    @Autowired
	private DeviseMapper deviseMapper;

	@Autowired
	private ProgrammeMapper programmeMapper;

    @Autowired
	private DeviseService deviseService;

	@Autowired
	private ProgrammeService programmeService;
	
    @Override
    public NiveauDTO createNiveau(NiveauDTO niveauDTO) throws Exception {
        
		// NiveauDTO object should not be null
		if (niveauDTO == null) {
			throw new Exception("Failed to create Niveau : provided NiveauDTO is null !");
		} else {
            NiveauEntity niveauEntity = niveauMapper.toEntity(niveauDTO);

			// Control the object's fields
			checkFields(niveauDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key DeviseEntity
			Long deviseId = niveauDTO.getDeviseId();
			DeviseDTO deviseDTO = deviseService.findDeviseById(deviseId);
			if (deviseDTO != null) {
				niveauEntity.setDeviseEntity(deviseMapper.toEntity(deviseDTO));
			} else {
				throw new Exception(String.format("Failed to create NiveauEntity : Devise with id %d not found !", deviseId));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ProgrammeEntity
			Long programmeId = niveauDTO.getProgrammeId();
			ProgrammeDTO programmeDTO = programmeService.findProgrammeById(programmeId);
			if (programmeDTO != null) {
				niveauEntity.setProgrammeEntity(programmeMapper.toEntity(programmeDTO));
			} else {
				throw new Exception(String.format("Failed to create NiveauEntity : Programme with id %d not found !", programmeId));
			}
			
			// Start user code
			
			// End user code

            NiveauEntity createdNiveauEntity = niveauRepository.save(niveauEntity);
            log.info("save() - Niveau with id {} created successfully", createdNiveauEntity.getId());

			// Start user code
			
			// End user code

            return niveauMapper.fromEntity(createdNiveauEntity);
        }
    }

    @Override
    public NiveauDTO findNiveauById(Long id) {
		if (id != null) {
			Optional<NiveauEntity> optionalNiveauEntity = niveauRepository.findById(id);
			if (optionalNiveauEntity.isPresent()) {
				NiveauEntity n = optionalNiveauEntity.get();
				log.info(n.toString());
				NiveauDTO dto = niveauMapper.fromEntity(n);
				log.info("dto ====>" + dto.toString());
				return dto;
			}
		}
		return null;
    }

    @Override
    public List<NiveauDTO> findAllNiveaus() {
        List<NiveauEntity> niveauEntityList = niveauRepository.findAll();
        List<NiveauDTO> NiveauDTOList = niveauEntityList
                .stream()
                .map(niveauMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} niveauEntityList found", NiveauDTOList.size());
        return NiveauDTOList;
    }

    @Override
    public NiveauDTO updateNiveau(NiveauDTO niveauDTO) throws Exception {

		// NiveauDTO object should not be null
		if (niveauDTO == null) {
			throw new Exception("Failed to update Niveau : provided NiveauDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(niveauDTO);

            Long niveauDTOId = niveauDTO.getId();
            NiveauEntity niveauEntity = niveauRepository.findById(niveauDTOId).orElse(null);

            if (niveauEntity == null) {
				throw new Exception(String.format("Failed to update Niveau : Niveau with id %d not found !", niveauDTOId));
			} else {
				
				// Copy attributes
				niveauEntity.setId(niveauDTO.getId());
				niveauEntity.setCode(niveauDTO.getCode());
				niveauEntity.setFraisInscription(niveauDTO.getFraisInscription());
				niveauEntity.setMensualite(niveauDTO.getMensualite());
				niveauEntity.setPrerequis(niveauDTO.getPrerequis());
				niveauEntity.setDateSuppression(niveauDTO.getDateSuppression());
				//niveauEntity.setClasseList(niveauDTO.getClasseList());
				//niveauEntity.setNiveauTypeTestList(niveauDTO.getNiveauTypeTestList());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key DeviseEntity
				Long deviseId = niveauDTO.getDeviseId();
				DeviseDTO deviseDTO = deviseService.findDeviseById(deviseId);
				if (deviseDTO != null) {
					niveauEntity.setDeviseEntity(deviseMapper.toEntity(deviseDTO));
				} else {
					throw new Exception(String.format("Failed to update NiveauEntity : Devise with id %d not found !", deviseId));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ProgrammeEntity
				Long programmeId = niveauDTO.getProgrammeId();
				ProgrammeDTO programmeDTO = programmeService.findProgrammeById(programmeId);
				if (programmeDTO != null) {
					niveauEntity.setProgrammeEntity(programmeMapper.toEntity(programmeDTO));
				} else {
					throw new Exception(String.format("Failed to update NiveauEntity : Programme with id %d not found !", programmeId));
				}

				// Start user code
				
				// End user code
                
                NiveauEntity updatedNiveauEntity = niveauRepository.save(niveauEntity);
                log.info("update() - NiveauEntity with id {} updated successfully", updatedNiveauEntity.getId());

				// Start user code
				
				// End user code

                return niveauMapper.fromEntity(updatedNiveauEntity);
            }
        }
    }

    @Override
    public void deleteNiveau(Long id) {
        if (id != null) {
            NiveauEntity niveauEntity = niveauRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Niveau with id " + id + " not found"));
            niveauRepository.delete(niveauEntity);
            log.info("delete() - Niveau with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Niveau. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findNiveauById(id) != null;
    }
	
	@Override
	public void checkFields(NiveauDTO niveauDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (niveauDTO.getId() == null) {
			throw new Exception("Attribute Id of niveauDTO should not be null !");
		}

		// Check Code
		if (niveauDTO.getCode() == null) {
			throw new Exception("Attribute Code of niveauDTO should not be null !");
		}

		// Check FraisInscription
		if (niveauDTO.getFraisInscription() == null) {
			throw new Exception("Attribute FraisInscription of niveauDTO should not be null !");
		}

		// Check Mensualite
		if (niveauDTO.getMensualite() == null) {
			throw new Exception("Attribute Mensualite of niveauDTO should not be null !");
		}

		// Check deviseId
		if (niveauDTO.getDeviseId() == null) {
			throw new Exception("Attribute deviseId of niveauDTO should not be null !");
		}

		// Check programmeId
		if (niveauDTO.getProgrammeId() == null) {
			throw new Exception("Attribute programmeId of niveauDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
