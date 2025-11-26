package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.PersonnelDTO;

import net.atos.alif.entities.PersonnelEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.PersonnelMapper;

import net.atos.alif.repository.PersonnelRepository;
import net.atos.alif.services.PersonnelService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link PersonnelService}
 */
@Slf4j
@Service
public class PersonnelServiceImpl implements PersonnelService {

    @Autowired
    private PersonnelRepository personnelRepository;

    @Autowired
    private PersonnelMapper personnelMapper;

    @Override
    public PersonnelDTO createPersonnel(PersonnelDTO personnelDTO) throws Exception {
        
		// PersonnelDTO object should not be null
		if (personnelDTO == null) {
			throw new Exception("Failed to create Personnel : provided PersonnelDTO is null !");
		} else {
            PersonnelEntity personnelEntity = personnelMapper.toEntity(personnelDTO);

			// Control the object's fields
			checkFields(personnelDTO);
			
			// Start user code
			
			// End user code

            PersonnelEntity createdPersonnelEntity = personnelRepository.save(personnelEntity);
            log.info("save() - Personnel with id {} created successfully", createdPersonnelEntity.getId());

			// Start user code
			
			// End user code

            return personnelMapper.fromEntity(createdPersonnelEntity);
        }
    }

    @Override
    public PersonnelDTO findPersonnelById(Long id) {
		if (id != null) {
			Optional<PersonnelEntity> optionalPersonnelEntity = personnelRepository.findById(id);
			if (optionalPersonnelEntity.isPresent()) {
				return personnelMapper.fromEntity(optionalPersonnelEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<PersonnelDTO> findAllPersonnels() {
        List<PersonnelEntity> personnelEntityList = personnelRepository.findAll();
        List<PersonnelDTO> PersonnelDTOList = personnelEntityList
                .stream()
                .map(personnelMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} personnelEntityList found", PersonnelDTOList.size());
        return PersonnelDTOList;
    }

    @Override
    public PersonnelDTO updatePersonnel(PersonnelDTO personnelDTO) throws Exception {

		// PersonnelDTO object should not be null
		if (personnelDTO == null) {
			throw new Exception("Failed to update Personnel : provided PersonnelDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(personnelDTO);

            Long personnelDTOId = personnelDTO.getId();
            PersonnelEntity personnelEntity = personnelRepository.findById(personnelDTOId).orElse(null);

            if (personnelEntity == null) {
				throw new Exception(String.format("Failed to update Personnel : Personnel with id %d not found !", personnelDTOId));
			} else {
				
				// Copy attributes
				personnelEntity.setMatricule(personnelDTO.getMatricule());
				personnelEntity.setPoste(personnelDTO.getPoste());
				personnelEntity.setDateSuppression(personnelDTO.getDateSuppression());

				
				// Start user code
				
				// End user code
                
                PersonnelEntity updatedPersonnelEntity = personnelRepository.save(personnelEntity);
                log.info("update() - PersonnelEntity with id {} updated successfully", updatedPersonnelEntity.getId());

				// Start user code
				
				// End user code

                return personnelMapper.fromEntity(updatedPersonnelEntity);
            }
        }
    }

    @Override
    public void deletePersonnel(Long id) {
        if (id != null) {
            PersonnelEntity personnelEntity = personnelRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Personnel with id " + id + " not found"));
            personnelRepository.delete(personnelEntity);
            log.info("delete() - Personnel with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Personnel. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findPersonnelById(id) != null;
    }
	
	@Override
	public void checkFields(PersonnelDTO personnelDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Matricule
		if (personnelDTO.getMatricule() == null) {
			throw new Exception("Attribute Matricule of personnelDTO should not be null !");
		}

		// Check Poste
		if (personnelDTO.getPoste() == null) {
			throw new Exception("Attribute Poste of personnelDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
