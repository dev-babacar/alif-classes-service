package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.SeanceDTO;
import net.atos.alif.dto.ClasseDTO;
import net.atos.alif.entities.SeanceEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.SeanceMapper;
import net.atos.alif.mappers.ClasseMapper;
import net.atos.alif.repository.SeanceRepository;
import net.atos.alif.services.SeanceService;
import net.atos.alif.services.ClasseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link SeanceService}
 */
@Slf4j
@Service
public class SeanceServiceImpl implements SeanceService {

    @Autowired
    private SeanceRepository seanceRepository;

    @Autowired
    private SeanceMapper seanceMapper;

    @Autowired
	private ClasseMapper classeMapper;

    @Autowired
	private ClasseService classeService;
	
    @Override
    public SeanceDTO createSeance(SeanceDTO seanceDTO) throws Exception {
        
		// SeanceDTO object should not be null
		if (seanceDTO == null) {
			throw new Exception("Failed to create Seance : provided SeanceDTO is null !");
		} else {
            SeanceEntity seanceEntity = seanceMapper.toEntity(seanceDTO);

			// Control the object's fields
			checkFields(seanceDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ClasseEntity
			Long classeId = seanceDTO.getClasseId();
			ClasseDTO classeDTO = classeService.findClasseById(classeId);
			if (classeDTO != null) {
				seanceEntity.setClasseEntity(classeMapper.toEntity(classeDTO));
			} else {
				throw new Exception(String.format("Failed to create SeanceEntity : Classe with id %d not found !", classeId));
			}
			
			// Start user code
			
			// End user code

            SeanceEntity createdSeanceEntity = seanceRepository.save(seanceEntity);
            log.info("save() - Seance with id {} created successfully", createdSeanceEntity.getId());

			// Start user code
			
			// End user code

            return seanceMapper.fromEntity(createdSeanceEntity);
        }
    }

    @Override
    public SeanceDTO findSeanceById(Long id) {
		if (id != null) {
			Optional<SeanceEntity> optionalSeanceEntity = seanceRepository.findById(id);
			if (optionalSeanceEntity.isPresent()) {
				return seanceMapper.fromEntity(optionalSeanceEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<SeanceDTO> findAllSeances() {
        List<SeanceEntity> seanceEntityList = seanceRepository.findAll();
        List<SeanceDTO> SeanceDTOList = seanceEntityList
                .stream()
                .map(seanceMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} seanceEntityList found", SeanceDTOList.size());
        return SeanceDTOList;
    }

    @Override
    public SeanceDTO updateSeance(SeanceDTO seanceDTO) throws Exception {

		// SeanceDTO object should not be null
		if (seanceDTO == null) {
			throw new Exception("Failed to update Seance : provided SeanceDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(seanceDTO);

            Long seanceDTOId = seanceDTO.getId();
            SeanceEntity seanceEntity = seanceRepository.findById(seanceDTOId).orElse(null);

            if (seanceEntity == null) {
				throw new Exception(String.format("Failed to update Seance : Seance with id %d not found !", seanceDTOId));
			} else {
				
				// Copy attributes
				seanceEntity.setId(seanceDTO.getId());
				seanceEntity.setJour(seanceDTO.getJour());
				seanceEntity.setHeureDebut(seanceDTO.getHeureDebut());
				seanceEntity.setHeureFin(seanceDTO.getHeureFin());
				seanceEntity.setTypeSeance(seanceDTO.getTypeSeance());
				seanceEntity.setDateSuppression(seanceDTO.getDateSuppression());
				//seanceEntity.setHistoriqueSeanceList(seanceDTO.getHistoriqueSeanceList());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ClasseEntity
				Long classeId = seanceDTO.getClasseId();
				ClasseDTO classeDTO = classeService.findClasseById(classeId);
				if (classeDTO != null) {
					seanceEntity.setClasseEntity(classeMapper.toEntity(classeDTO));
				} else {
					throw new Exception(String.format("Failed to update SeanceEntity : Classe with id %d not found !", classeId));
				}

				// Start user code
				
				// End user code
                
                SeanceEntity updatedSeanceEntity = seanceRepository.save(seanceEntity);
                log.info("update() - SeanceEntity with id {} updated successfully", updatedSeanceEntity.getId());

				// Start user code
				
				// End user code

                return seanceMapper.fromEntity(updatedSeanceEntity);
            }
        }
    }

    @Override
    public void deleteSeance(Long id) {
        if (id != null) {
            SeanceEntity seanceEntity = seanceRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Seance with id " + id + " not found"));
            seanceRepository.delete(seanceEntity);
            log.info("delete() - Seance with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Seance. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findSeanceById(id) != null;
    }
	
	@Override
	public void checkFields(SeanceDTO seanceDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (seanceDTO.getId() == null) {
			throw new Exception("Attribute Id of seanceDTO should not be null !");
		}

		// Check Jour
		if (seanceDTO.getJour() == null) {
			throw new Exception("Attribute Jour of seanceDTO should not be null !");
		}

		// Check HeureDebut
		if (seanceDTO.getHeureDebut() == null) {
			throw new Exception("Attribute HeureDebut of seanceDTO should not be null !");
		}

		// Check HeureFin
		if (seanceDTO.getHeureFin() == null) {
			throw new Exception("Attribute HeureFin of seanceDTO should not be null !");
		}

		// Check TypeSeance
		if (seanceDTO.getTypeSeance() == null) {
			throw new Exception("Attribute TypeSeance of seanceDTO should not be null !");
		}

		// Check classeId
		if (seanceDTO.getClasseId() == null) {
			throw new Exception("Attribute classeId of seanceDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
