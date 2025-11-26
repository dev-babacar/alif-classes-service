package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.TypeTestDTO;

import net.atos.alif.entities.TypeTestEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.TypeTestMapper;

import net.atos.alif.repository.TypeTestRepository;
import net.atos.alif.services.TypeTestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link TypeTestService}
 */
@Slf4j
@Service
public class TypeTestServiceImpl implements TypeTestService {

    @Autowired
    private TypeTestRepository typeTestRepository;

    @Autowired
    private TypeTestMapper typeTestMapper;

    @Override
    public TypeTestDTO createTypeTest(TypeTestDTO typeTestDTO) throws Exception {
        
		// TypeTestDTO object should not be null
		if (typeTestDTO == null) {
			throw new Exception("Failed to create TypeTest : provided TypeTestDTO is null !");
		} else {
            TypeTestEntity typeTestEntity = typeTestMapper.toEntity(typeTestDTO);

			// Control the object's fields
			checkFields(typeTestDTO);
			
			// Start user code
			
			// End user code

            TypeTestEntity createdTypeTestEntity = typeTestRepository.save(typeTestEntity);
            log.info("save() - TypeTest with id {} created successfully", createdTypeTestEntity.getId());

			// Start user code
			
			// End user code

            return typeTestMapper.fromEntity(createdTypeTestEntity);
        }
    }

    @Override
    public TypeTestDTO findTypeTestById(Long id) {
		if (id != null) {
			Optional<TypeTestEntity> optionalTypeTestEntity = typeTestRepository.findById(id);
			if (optionalTypeTestEntity.isPresent()) {
				return typeTestMapper.fromEntity(optionalTypeTestEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<TypeTestDTO> findAllTypeTests() {
        List<TypeTestEntity> typeTestEntityList = typeTestRepository.findAll();
        List<TypeTestDTO> TypeTestDTOList = typeTestEntityList
                .stream()
                .map(typeTestMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} typeTestEntityList found", TypeTestDTOList.size());
        return TypeTestDTOList;
    }

    @Override
    public TypeTestDTO updateTypeTest(TypeTestDTO typeTestDTO) throws Exception {

		// TypeTestDTO object should not be null
		if (typeTestDTO == null) {
			throw new Exception("Failed to update TypeTest : provided TypeTestDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(typeTestDTO);

            Long typeTestDTOId = typeTestDTO.getId();
            TypeTestEntity typeTestEntity = typeTestRepository.findById(typeTestDTOId).orElse(null);

            if (typeTestEntity == null) {
				throw new Exception(String.format("Failed to update TypeTest : TypeTest with id %d not found !", typeTestDTOId));
			} else {
				
				// Copy attributes
				typeTestEntity.setId(typeTestDTO.getId());
				typeTestEntity.setLibelle(typeTestDTO.getLibelle());
				typeTestEntity.setModeTest(typeTestDTO.getModeTest());
				typeTestEntity.setDateSuppression(typeTestDTO.getDateSuppression());
				//typeTestEntity.setNiveauTypeTestList(typeTestDTO.getNiveauTypeTestList());

				
				// Start user code
				
				// End user code
                
                TypeTestEntity updatedTypeTestEntity = typeTestRepository.save(typeTestEntity);
                log.info("update() - TypeTestEntity with id {} updated successfully", updatedTypeTestEntity.getId());

				// Start user code
				
				// End user code

                return typeTestMapper.fromEntity(updatedTypeTestEntity);
            }
        }
    }

    @Override
    public void deleteTypeTest(Long id) {
        if (id != null) {
            TypeTestEntity typeTestEntity = typeTestRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("TypeTest with id " + id + " not found"));
            typeTestRepository.delete(typeTestEntity);
            log.info("delete() - TypeTest with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete TypeTest. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findTypeTestById(id) != null;
    }
	
	@Override
	public void checkFields(TypeTestDTO typeTestDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (typeTestDTO.getId() == null) {
			throw new Exception("Attribute Id of typeTestDTO should not be null !");
		}

		// Check Libelle
		if (typeTestDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of typeTestDTO should not be null !");
		}

		// Check ModeTest
		if (typeTestDTO.getModeTest() == null) {
			throw new Exception("Attribute ModeTest of typeTestDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
