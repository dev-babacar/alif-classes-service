package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.PaysDTO;

import net.atos.alif.entities.PaysEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.PaysMapper;

import net.atos.alif.repository.PaysRepository;
import net.atos.alif.services.PaysService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link PaysService}
 */
@Slf4j
@Service
public class PaysServiceImpl implements PaysService {

    @Autowired
    private PaysRepository paysRepository;

    @Autowired
    private PaysMapper paysMapper;

    @Override
    public PaysDTO createPays(PaysDTO paysDTO) throws Exception {
        
		// PaysDTO object should not be null
		if (paysDTO == null) {
			throw new Exception("Failed to create Pays : provided PaysDTO is null !");
		} else {
            PaysEntity paysEntity = paysMapper.toEntity(paysDTO);

			// Control the object's fields
			checkFields(paysDTO);
			
			// Start user code
			
			// End user code

            PaysEntity createdPaysEntity = paysRepository.save(paysEntity);
            log.info("save() - Pays with id {} created successfully", createdPaysEntity.getId());

			// Start user code
			
			// End user code

            return paysMapper.fromEntity(createdPaysEntity);
        }
    }

    @Override
    public PaysDTO findPaysById(Long id) {
		if (id != null) {
			Optional<PaysEntity> optionalPaysEntity = paysRepository.findById(id);
			if (optionalPaysEntity.isPresent()) {
				return paysMapper.fromEntity(optionalPaysEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<PaysDTO> findAllPayss() {
        List<PaysEntity> paysEntityList = paysRepository.findAll();
        List<PaysDTO> PaysDTOList = paysEntityList
                .stream()
                .map(paysMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} paysEntityList found", PaysDTOList.size());
        return PaysDTOList;
    }

    @Override
    public PaysDTO updatePays(PaysDTO paysDTO) throws Exception {

		// PaysDTO object should not be null
		if (paysDTO == null) {
			throw new Exception("Failed to update Pays : provided PaysDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(paysDTO);

            Long paysDTOId = paysDTO.getId();
            PaysEntity paysEntity = paysRepository.findById(paysDTOId).orElse(null);

            if (paysEntity == null) {
				throw new Exception(String.format("Failed to update Pays : Pays with id %d not found !", paysDTOId));
			} else {
				
				// Copy attributes
				paysEntity.setId(paysDTO.getId());
				paysEntity.setCode(paysDTO.getCode());
				paysEntity.setLibelle(paysDTO.getLibelle());
				paysEntity.setDateSuppression(paysDTO.getDateSuppression());
				//paysEntity.setDeviseList(paysDTO.getDeviseList());

				
				// Start user code
				
				// End user code
                
                PaysEntity updatedPaysEntity = paysRepository.save(paysEntity);
                log.info("update() - PaysEntity with id {} updated successfully", updatedPaysEntity.getId());

				// Start user code
				
				// End user code

                return paysMapper.fromEntity(updatedPaysEntity);
            }
        }
    }

    @Override
    public void deletePays(Long id) {
        if (id != null) {
            PaysEntity paysEntity = paysRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Pays with id " + id + " not found"));
            paysRepository.delete(paysEntity);
            log.info("delete() - Pays with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Pays. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findPaysById(id) != null;
    }
	
	@Override
	public void checkFields(PaysDTO paysDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (paysDTO.getId() == null) {
			throw new Exception("Attribute Id of paysDTO should not be null !");
		}

		// Check Code
		if (paysDTO.getCode() == null) {
			throw new Exception("Attribute Code of paysDTO should not be null !");
		}

		// Check Libelle
		if (paysDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of paysDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
