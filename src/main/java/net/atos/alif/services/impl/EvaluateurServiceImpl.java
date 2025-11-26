package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.EvaluateurDTO;
import net.atos.alif.dto.FormateurDTO;
import net.atos.alif.entities.EvaluateurEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.EvaluateurMapper;
import net.atos.alif.mappers.FormateurMapper;
import net.atos.alif.repository.EvaluateurRepository;
import net.atos.alif.services.EvaluateurService;
import net.atos.alif.services.FormateurService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link EvaluateurService}
 */
@Slf4j
@Service
public class EvaluateurServiceImpl implements EvaluateurService {

    @Autowired
    private EvaluateurRepository evaluateurRepository;

    @Autowired
    private EvaluateurMapper evaluateurMapper;

    @Autowired
	private FormateurMapper formateurMapper;

    @Autowired
	private FormateurService formateurService;
	
    @Override
    public EvaluateurDTO createEvaluateur(EvaluateurDTO evaluateurDTO) throws Exception {
        
		// EvaluateurDTO object should not be null
		if (evaluateurDTO == null) {
			throw new Exception("Failed to create Evaluateur : provided EvaluateurDTO is null !");
		} else {
            EvaluateurEntity evaluateurEntity = evaluateurMapper.toEntity(evaluateurDTO);

			// Control the object's fields
			checkFields(evaluateurDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key FormateurEntity
			Long formateurId = evaluateurDTO.getFormateurId();
			FormateurDTO formateurDTO = formateurService.findFormateurById(formateurId);
			if (formateurDTO != null) {
				evaluateurEntity.setFormateurEntity(formateurMapper.toEntity(formateurDTO));
			} else {
				throw new Exception(String.format("Failed to create EvaluateurEntity : Formateur with id %d not found !", formateurId));
			}
			
			// Start user code
			
			// End user code

            EvaluateurEntity createdEvaluateurEntity = evaluateurRepository.save(evaluateurEntity);
            log.info("save() - Evaluateur with id {} created successfully", createdEvaluateurEntity.getId());

			// Start user code
			
			// End user code

            return evaluateurMapper.fromEntity(createdEvaluateurEntity);
        }
    }

    @Override
    public EvaluateurDTO findEvaluateurById(Long id) {
		if (id != null) {
			Optional<EvaluateurEntity> optionalEvaluateurEntity = evaluateurRepository.findById(id);
			if (optionalEvaluateurEntity.isPresent()) {
				return evaluateurMapper.fromEntity(optionalEvaluateurEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<EvaluateurDTO> findAllEvaluateurs() {
        List<EvaluateurEntity> evaluateurEntityList = evaluateurRepository.findAll();
        List<EvaluateurDTO> EvaluateurDTOList = evaluateurEntityList
                .stream()
                .map(evaluateurMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} evaluateurEntityList found", EvaluateurDTOList.size());
        return EvaluateurDTOList;
    }

    @Override
    public EvaluateurDTO updateEvaluateur(EvaluateurDTO evaluateurDTO) throws Exception {

		// EvaluateurDTO object should not be null
		if (evaluateurDTO == null) {
			throw new Exception("Failed to update Evaluateur : provided EvaluateurDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(evaluateurDTO);

            Long evaluateurDTOId = evaluateurDTO.getId();
            EvaluateurEntity evaluateurEntity = evaluateurRepository.findById(evaluateurDTOId).orElse(null);

            if (evaluateurEntity == null) {
				throw new Exception(String.format("Failed to update Evaluateur : Evaluateur with id %d not found !", evaluateurDTOId));
			} else {
				
				// Copy attributes
				evaluateurEntity.setId(evaluateurDTO.getId());
				evaluateurEntity.setDateSuppression(evaluateurDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key FormateurEntity
				Long formateurId = evaluateurDTO.getFormateurId();
				FormateurDTO formateurDTO = formateurService.findFormateurById(formateurId);
				if (formateurDTO != null) {
					evaluateurEntity.setFormateurEntity(formateurMapper.toEntity(formateurDTO));
				} else {
					throw new Exception(String.format("Failed to update EvaluateurEntity : Formateur with id %d not found !", formateurId));
				}

				// Start user code
				
				// End user code
                
                EvaluateurEntity updatedEvaluateurEntity = evaluateurRepository.save(evaluateurEntity);
                log.info("update() - EvaluateurEntity with id {} updated successfully", updatedEvaluateurEntity.getId());

				// Start user code
				
				// End user code

                return evaluateurMapper.fromEntity(updatedEvaluateurEntity);
            }
        }
    }

    @Override
    public void deleteEvaluateur(Long id) {
        if (id != null) {
            EvaluateurEntity evaluateurEntity = evaluateurRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Evaluateur with id " + id + " not found"));
            evaluateurRepository.delete(evaluateurEntity);
            log.info("delete() - Evaluateur with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Evaluateur. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findEvaluateurById(id) != null;
    }
	
	@Override
	public void checkFields(EvaluateurDTO evaluateurDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (evaluateurDTO.getId() == null) {
			throw new Exception("Attribute Id of evaluateurDTO should not be null !");
		}

		// Check formateurId
		if (evaluateurDTO.getFormateurId() == null) {
			throw new Exception("Attribute formateurId of evaluateurDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
