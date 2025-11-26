package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.HistoriqueSeanceDTO;
import net.atos.alif.dto.SeanceDTO;
import net.atos.alif.entities.HistoriqueSeanceEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.HistoriqueSeanceMapper;
import net.atos.alif.mappers.SeanceMapper;
import net.atos.alif.repository.HistoriqueSeanceRepository;
import net.atos.alif.services.HistoriqueSeanceService;
import net.atos.alif.services.SeanceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link HistoriqueSeanceService}
 */
@Slf4j
@Service
public class HistoriqueSeanceServiceImpl implements HistoriqueSeanceService {

    @Autowired
    private HistoriqueSeanceRepository historiqueSeanceRepository;

    @Autowired
    private HistoriqueSeanceMapper historiqueSeanceMapper;

    @Autowired
	private SeanceMapper seanceMapper;

    @Autowired
	private SeanceService seanceService;
	
    @Override
    public HistoriqueSeanceDTO createHistoriqueSeance(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception {
        
		// HistoriqueSeanceDTO object should not be null
		if (historiqueSeanceDTO == null) {
			throw new Exception("Failed to create HistoriqueSeance : provided HistoriqueSeanceDTO is null !");
		} else {
            HistoriqueSeanceEntity historiqueSeanceEntity = historiqueSeanceMapper.toEntity(historiqueSeanceDTO);

			// Control the object's fields
			checkFields(historiqueSeanceDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key SeanceEntity
			Long seanceId = historiqueSeanceDTO.getSeanceId();
			SeanceDTO seanceDTO = seanceService.findSeanceById(seanceId);
			if (seanceDTO != null) {
				historiqueSeanceEntity.setSeanceEntity(seanceMapper.toEntity(seanceDTO));
			} else {
				throw new Exception(String.format("Failed to create HistoriqueSeanceEntity : Seance with id %d not found !", seanceId));
			}
			
			// Start user code
			
			// End user code

            HistoriqueSeanceEntity createdHistoriqueSeanceEntity = historiqueSeanceRepository.save(historiqueSeanceEntity);
            log.info("save() - HistoriqueSeance with id {} created successfully", createdHistoriqueSeanceEntity.getId());

			// Start user code
			
			// End user code

            return historiqueSeanceMapper.fromEntity(createdHistoriqueSeanceEntity);
        }
    }

    @Override
    public HistoriqueSeanceDTO findHistoriqueSeanceById(Long id) {
		if (id != null) {
			Optional<HistoriqueSeanceEntity> optionalHistoriqueSeanceEntity = historiqueSeanceRepository.findById(id);
			if (optionalHistoriqueSeanceEntity.isPresent()) {
				return historiqueSeanceMapper.fromEntity(optionalHistoriqueSeanceEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<HistoriqueSeanceDTO> findAllHistoriqueSeances() {
        List<HistoriqueSeanceEntity> historiqueSeanceEntityList = historiqueSeanceRepository.findAll();
        List<HistoriqueSeanceDTO> HistoriqueSeanceDTOList = historiqueSeanceEntityList
                .stream()
                .map(historiqueSeanceMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} historiqueSeanceEntityList found", HistoriqueSeanceDTOList.size());
        return HistoriqueSeanceDTOList;
    }

    @Override
    public HistoriqueSeanceDTO updateHistoriqueSeance(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception {

		// HistoriqueSeanceDTO object should not be null
		if (historiqueSeanceDTO == null) {
			throw new Exception("Failed to update HistoriqueSeance : provided HistoriqueSeanceDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(historiqueSeanceDTO);

            Long historiqueSeanceDTOId = historiqueSeanceDTO.getId();
            HistoriqueSeanceEntity historiqueSeanceEntity = historiqueSeanceRepository.findById(historiqueSeanceDTOId).orElse(null);

            if (historiqueSeanceEntity == null) {
				throw new Exception(String.format("Failed to update HistoriqueSeance : HistoriqueSeance with id %d not found !", historiqueSeanceDTOId));
			} else {
				
				// Copy attributes
				historiqueSeanceEntity.setId(historiqueSeanceDTO.getId());
				historiqueSeanceEntity.setDateSuppression(historiqueSeanceDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key SeanceEntity
				Long seanceId = historiqueSeanceDTO.getSeanceId();
				SeanceDTO seanceDTO = seanceService.findSeanceById(seanceId);
				if (seanceDTO != null) {
					historiqueSeanceEntity.setSeanceEntity(seanceMapper.toEntity(seanceDTO));
				} else {
					throw new Exception(String.format("Failed to update HistoriqueSeanceEntity : Seance with id %d not found !", seanceId));
				}

				// Start user code
				
				// End user code
                
                HistoriqueSeanceEntity updatedHistoriqueSeanceEntity = historiqueSeanceRepository.save(historiqueSeanceEntity);
                log.info("update() - HistoriqueSeanceEntity with id {} updated successfully", updatedHistoriqueSeanceEntity.getId());

				// Start user code
				
				// End user code

                return historiqueSeanceMapper.fromEntity(updatedHistoriqueSeanceEntity);
            }
        }
    }

    @Override
    public void deleteHistoriqueSeance(Long id) {
        if (id != null) {
            HistoriqueSeanceEntity historiqueSeanceEntity = historiqueSeanceRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("HistoriqueSeance with id " + id + " not found"));
            historiqueSeanceRepository.delete(historiqueSeanceEntity);
            log.info("delete() - HistoriqueSeance with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete HistoriqueSeance. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findHistoriqueSeanceById(id) != null;
    }
	
	@Override
	public void checkFields(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (historiqueSeanceDTO.getId() == null) {
			throw new Exception("Attribute Id of historiqueSeanceDTO should not be null !");
		}

		// Check seanceId
		if (historiqueSeanceDTO.getSeanceId() == null) {
			throw new Exception("Attribute seanceId of historiqueSeanceDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
