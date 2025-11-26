package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.FormateurDTO;
import net.atos.alif.dto.StagiaireDTO;
import net.atos.alif.entities.FormateurEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.FormateurMapper;
import net.atos.alif.mappers.StagiaireMapper;
import net.atos.alif.repository.FormateurRepository;
import net.atos.alif.services.FormateurService;
import net.atos.alif.services.StagiaireService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link FormateurService}
 */
@Slf4j
@Service
public class FormateurServiceImpl implements FormateurService {

    @Autowired
    private FormateurRepository formateurRepository;

    @Autowired
    private FormateurMapper formateurMapper;

    @Autowired
	private StagiaireMapper stagiaireMapper;

    @Autowired
	private StagiaireService stagiaireService;
	
    @Override
    public FormateurDTO createFormateur(FormateurDTO formateurDTO) throws Exception {
        
		// FormateurDTO object should not be null
		if (formateurDTO == null) {
			throw new Exception("Failed to create Formateur : provided FormateurDTO is null !");
		} else {
            FormateurEntity formateurEntity = formateurMapper.toEntity(formateurDTO);

			// Control the object's fields
			checkFields(formateurDTO);
			
			// From template : service-impl-control-non-feign-client-01-template-java.tpl
			// Set optional foreign key StagiaireEntity
			StagiaireDTO stagiaireDTO = stagiaireService.findStagiaireById(formateurDTO.getStagiaireId());
			if (stagiaireDTO != null) {
				formateurEntity.setStagiaireEntity(stagiaireMapper.toEntity(stagiaireDTO));
			}
			
			// Start user code
			
			// End user code

            FormateurEntity createdFormateurEntity = formateurRepository.save(formateurEntity);
            log.info("save() - Formateur with id {} created successfully", createdFormateurEntity.getId());

			// Start user code
			
			// End user code

            return formateurMapper.fromEntity(createdFormateurEntity);
        }
    }

    @Override
    public FormateurDTO findFormateurById(Long id) {
		if (id != null) {
			Optional<FormateurEntity> optionalFormateurEntity = formateurRepository.findById(id);
			if (optionalFormateurEntity.isPresent()) {
				return formateurMapper.fromEntity(optionalFormateurEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<FormateurDTO> findAllFormateurs() {
        List<FormateurEntity> formateurEntityList = formateurRepository.findAll();
        List<FormateurDTO> FormateurDTOList = formateurEntityList
                .stream()
                .map(formateurMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} formateurEntityList found", FormateurDTOList.size());
        return FormateurDTOList;
    }

    @Override
    public FormateurDTO updateFormateur(FormateurDTO formateurDTO) throws Exception {

		// FormateurDTO object should not be null
		if (formateurDTO == null) {
			throw new Exception("Failed to update Formateur : provided FormateurDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(formateurDTO);

            Long formateurDTOId = formateurDTO.getId();
            FormateurEntity formateurEntity = formateurRepository.findById(formateurDTOId).orElse(null);

            if (formateurEntity == null) {
				throw new Exception(String.format("Failed to update Formateur : Formateur with id %d not found !", formateurDTOId));
			} else {
				
				// Copy attributes
				formateurEntity.setMatricule(formateurDTO.getMatricule());
				formateurEntity.setStatut(formateurDTO.getStatut());
				//formateurEntity.setClasseList(formateurDTO.getClasseList());
				//formateurEntity.setEvaluateurList(formateurDTO.getEvaluateurList());

				
				// From template : service-impl-control-non-feign-client-01-template-java.tpl
				// Set optional foreign key StagiaireEntity
				StagiaireDTO stagiaireDTO = stagiaireService.findStagiaireById(formateurDTO.getStagiaireId());
				if (stagiaireDTO != null) {
					formateurEntity.setStagiaireEntity(stagiaireMapper.toEntity(stagiaireDTO));
				}

				// Start user code
				
				// End user code
                
                FormateurEntity updatedFormateurEntity = formateurRepository.save(formateurEntity);
                log.info("update() - FormateurEntity with id {} updated successfully", updatedFormateurEntity.getId());

				// Start user code
				
				// End user code

                return formateurMapper.fromEntity(updatedFormateurEntity);
            }
        }
    }

    @Override
    public void deleteFormateur(Long id) {
        if (id != null) {
            FormateurEntity formateurEntity = formateurRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Formateur with id " + id + " not found"));
            formateurRepository.delete(formateurEntity);
            log.info("delete() - Formateur with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Formateur. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findFormateurById(id) != null;
    }
	
	@Override
	public void checkFields(FormateurDTO formateurDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Matricule
		if (formateurDTO.getMatricule() == null) {
			throw new Exception("Attribute Matricule of formateurDTO should not be null !");
		}

		// Check Statut
		if (formateurDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of formateurDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
