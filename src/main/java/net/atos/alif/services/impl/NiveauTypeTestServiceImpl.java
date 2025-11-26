package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.NiveauTypeTestDTO;
import net.atos.alif.dto.NiveauDTO;
import net.atos.alif.dto.TypeTestDTO;
import net.atos.alif.entities.NiveauTypeTestEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.NiveauTypeTestMapper;
import net.atos.alif.mappers.NiveauMapper;
import net.atos.alif.mappers.TypeTestMapper;
import net.atos.alif.repository.NiveauTypeTestRepository;
import net.atos.alif.services.NiveauTypeTestService;
import net.atos.alif.services.NiveauService;
import net.atos.alif.services.TypeTestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link NiveauTypeTestService}
 */
@Slf4j
@Service
public class NiveauTypeTestServiceImpl implements NiveauTypeTestService {

    @Autowired
    private NiveauTypeTestRepository niveauTypeTestRepository;

    @Autowired
    private NiveauTypeTestMapper niveauTypeTestMapper;

    @Autowired
	private NiveauMapper niveauMapper;

	@Autowired
	private TypeTestMapper typeTestMapper;

    @Autowired
	private NiveauService niveauService;

	@Autowired
	private TypeTestService typeTestService;
	
    @Override
    public NiveauTypeTestDTO createNiveauTypeTest(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception {
        
		// NiveauTypeTestDTO object should not be null
		if (niveauTypeTestDTO == null) {
			throw new Exception("Failed to create NiveauTypeTest : provided NiveauTypeTestDTO is null !");
		} else {
            NiveauTypeTestEntity niveauTypeTestEntity = niveauTypeTestMapper.toEntity(niveauTypeTestDTO);

			// Control the object's fields
			checkFields(niveauTypeTestDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key NiveauEntity
			Long niveauId = niveauTypeTestDTO.getNiveauId();
			NiveauDTO niveauDTO = niveauService.findNiveauById(niveauId);
			if (niveauDTO != null) {
				niveauTypeTestEntity.setNiveauEntity(niveauMapper.toEntity(niveauDTO));
			} else {
				throw new Exception(String.format("Failed to create NiveauTypeTestEntity : Niveau with id %d not found !", niveauId));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key TypeTestEntity
			Long typeTestId = niveauTypeTestDTO.getTypeTestId();
			TypeTestDTO typeTestDTO = typeTestService.findTypeTestById(typeTestId);
			if (typeTestDTO != null) {
				niveauTypeTestEntity.setTypeTestEntity(typeTestMapper.toEntity(typeTestDTO));
			} else {
				throw new Exception(String.format("Failed to create NiveauTypeTestEntity : TypeTest with id %d not found !", typeTestId));
			}
			
			// Start user code
			
			// End user code

            NiveauTypeTestEntity createdNiveauTypeTestEntity = niveauTypeTestRepository.save(niveauTypeTestEntity);
            log.info("save() - NiveauTypeTest with id {} created successfully", createdNiveauTypeTestEntity.getId());

			// Start user code
			
			// End user code

            return niveauTypeTestMapper.fromEntity(createdNiveauTypeTestEntity);
        }
    }

    @Override
    public NiveauTypeTestDTO findNiveauTypeTestById(Long id) {
		if (id != null) {
			Optional<NiveauTypeTestEntity> optionalNiveauTypeTestEntity = niveauTypeTestRepository.findById(id);
			if (optionalNiveauTypeTestEntity.isPresent()) {
				return niveauTypeTestMapper.fromEntity(optionalNiveauTypeTestEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<NiveauTypeTestDTO> findAllNiveauTypeTests() {
        List<NiveauTypeTestEntity> niveauTypeTestEntityList = niveauTypeTestRepository.findAll();
        List<NiveauTypeTestDTO> NiveauTypeTestDTOList = niveauTypeTestEntityList
                .stream()
                .map(niveauTypeTestMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} niveauTypeTestEntityList found", NiveauTypeTestDTOList.size());
        return NiveauTypeTestDTOList;
    }

    @Override
    public NiveauTypeTestDTO updateNiveauTypeTest(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception {

		// NiveauTypeTestDTO object should not be null
		if (niveauTypeTestDTO == null) {
			throw new Exception("Failed to update NiveauTypeTest : provided NiveauTypeTestDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(niveauTypeTestDTO);

            Long niveauTypeTestDTOId = niveauTypeTestDTO.getId();
            NiveauTypeTestEntity niveauTypeTestEntity = niveauTypeTestRepository.findById(niveauTypeTestDTOId).orElse(null);

            if (niveauTypeTestEntity == null) {
				throw new Exception(String.format("Failed to update NiveauTypeTest : NiveauTypeTest with id %d not found !", niveauTypeTestDTOId));
			} else {
				
				// Copy attributes
				niveauTypeTestEntity.setId(niveauTypeTestDTO.getId());
				niveauTypeTestEntity.setDateSuppression(niveauTypeTestDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key NiveauEntity
				Long niveauId = niveauTypeTestDTO.getNiveauId();
				NiveauDTO niveauDTO = niveauService.findNiveauById(niveauId);
				if (niveauDTO != null) {
					niveauTypeTestEntity.setNiveauEntity(niveauMapper.toEntity(niveauDTO));
				} else {
					throw new Exception(String.format("Failed to update NiveauTypeTestEntity : Niveau with id %d not found !", niveauId));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key TypeTestEntity
				Long typeTestId = niveauTypeTestDTO.getTypeTestId();
				TypeTestDTO typeTestDTO = typeTestService.findTypeTestById(typeTestId);
				if (typeTestDTO != null) {
					niveauTypeTestEntity.setTypeTestEntity(typeTestMapper.toEntity(typeTestDTO));
				} else {
					throw new Exception(String.format("Failed to update NiveauTypeTestEntity : TypeTest with id %d not found !", typeTestId));
				}

				// Start user code
				
				// End user code
                
                NiveauTypeTestEntity updatedNiveauTypeTestEntity = niveauTypeTestRepository.save(niveauTypeTestEntity);
                log.info("update() - NiveauTypeTestEntity with id {} updated successfully", updatedNiveauTypeTestEntity.getId());

				// Start user code
				
				// End user code

                return niveauTypeTestMapper.fromEntity(updatedNiveauTypeTestEntity);
            }
        }
    }

    @Override
    public void deleteNiveauTypeTest(Long id) {
        if (id != null) {
            NiveauTypeTestEntity niveauTypeTestEntity = niveauTypeTestRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("NiveauTypeTest with id " + id + " not found"));
            niveauTypeTestRepository.delete(niveauTypeTestEntity);
            log.info("delete() - NiveauTypeTest with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete NiveauTypeTest. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findNiveauTypeTestById(id) != null;
    }
	
	@Override
	public void checkFields(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (niveauTypeTestDTO.getId() == null) {
			throw new Exception("Attribute Id of niveauTypeTestDTO should not be null !");
		}

		// Check niveauId
		if (niveauTypeTestDTO.getNiveauId() == null) {
			throw new Exception("Attribute niveauId of niveauTypeTestDTO should not be null !");
		}

		// Check typeTestId
		if (niveauTypeTestDTO.getTypeTestId() == null) {
			throw new Exception("Attribute typeTestId of niveauTypeTestDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
