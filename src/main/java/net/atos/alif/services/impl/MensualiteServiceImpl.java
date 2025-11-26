package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.MensualiteDTO;
import net.atos.alif.dto.ClasseDTO;
import net.atos.alif.entities.MensualiteEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.MensualiteMapper;
import net.atos.alif.mappers.ClasseMapper;
import net.atos.alif.repository.MensualiteRepository;
import net.atos.alif.services.MensualiteService;
import net.atos.alif.services.ClasseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link MensualiteService}
 */
@Slf4j
@Service
public class MensualiteServiceImpl implements MensualiteService {

    @Autowired
    private MensualiteRepository mensualiteRepository;

    @Autowired
    private MensualiteMapper mensualiteMapper;

    @Autowired
	private ClasseMapper classeMapper;

    @Autowired
	private ClasseService classeService;
	
    @Override
    public MensualiteDTO createMensualite(MensualiteDTO mensualiteDTO) throws Exception {
        
		// MensualiteDTO object should not be null
		if (mensualiteDTO == null) {
			throw new Exception("Failed to create Mensualite : provided MensualiteDTO is null !");
		} else {
            MensualiteEntity mensualiteEntity = mensualiteMapper.toEntity(mensualiteDTO);

			// Control the object's fields
			checkFields(mensualiteDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ClasseEntity
			Long classeId = mensualiteDTO.getClasseId();
			ClasseDTO classeDTO = classeService.findClasseById(classeId);
			if (classeDTO != null) {
				mensualiteEntity.setClasseEntity(classeMapper.toEntity(classeDTO));
			} else {
				throw new Exception(String.format("Failed to create MensualiteEntity : Classe with id %d not found !", classeId));
			}
			
			// Start user code
			
			// End user code

            MensualiteEntity createdMensualiteEntity = mensualiteRepository.save(mensualiteEntity);
            log.info("save() - Mensualite with id {} created successfully", createdMensualiteEntity.getId());

			// Start user code
			
			// End user code

            return mensualiteMapper.fromEntity(createdMensualiteEntity);
        }
    }

    @Override
    public MensualiteDTO findMensualiteById(Long id) {
		if (id != null) {
			Optional<MensualiteEntity> optionalMensualiteEntity = mensualiteRepository.findById(id);
			if (optionalMensualiteEntity.isPresent()) {
				return mensualiteMapper.fromEntity(optionalMensualiteEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<MensualiteDTO> findAllMensualites() {
        List<MensualiteEntity> mensualiteEntityList = mensualiteRepository.findAll();
        List<MensualiteDTO> MensualiteDTOList = mensualiteEntityList
                .stream()
                .map(mensualiteMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} mensualiteEntityList found", MensualiteDTOList.size());
        return MensualiteDTOList;
    }

    @Override
    public MensualiteDTO updateMensualite(MensualiteDTO mensualiteDTO) throws Exception {

		// MensualiteDTO object should not be null
		if (mensualiteDTO == null) {
			throw new Exception("Failed to update Mensualite : provided MensualiteDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(mensualiteDTO);

            Long mensualiteDTOId = mensualiteDTO.getId();
            MensualiteEntity mensualiteEntity = mensualiteRepository.findById(mensualiteDTOId).orElse(null);

            if (mensualiteEntity == null) {
				throw new Exception(String.format("Failed to update Mensualite : Mensualite with id %d not found !", mensualiteDTOId));
			} else {
				
				// Copy attributes
				mensualiteEntity.setId(mensualiteDTO.getId());
				mensualiteEntity.setNumero(mensualiteDTO.getNumero());
				mensualiteEntity.setLibelle(mensualiteDTO.getLibelle());
				mensualiteEntity.setDateDebut(mensualiteDTO.getDateDebut());
				mensualiteEntity.setDateFin(mensualiteDTO.getDateFin());
				mensualiteEntity.setDateSuppression(mensualiteDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ClasseEntity
				Long classeId = mensualiteDTO.getClasseId();
				ClasseDTO classeDTO = classeService.findClasseById(classeId);
				if (classeDTO != null) {
					mensualiteEntity.setClasseEntity(classeMapper.toEntity(classeDTO));
				} else {
					throw new Exception(String.format("Failed to update MensualiteEntity : Classe with id %d not found !", classeId));
				}

				// Start user code
				
				// End user code
                
                MensualiteEntity updatedMensualiteEntity = mensualiteRepository.save(mensualiteEntity);
                log.info("update() - MensualiteEntity with id {} updated successfully", updatedMensualiteEntity.getId());

				// Start user code
				
				// End user code

                return mensualiteMapper.fromEntity(updatedMensualiteEntity);
            }
        }
    }

    @Override
    public void deleteMensualite(Long id) {
        if (id != null) {
            MensualiteEntity mensualiteEntity = mensualiteRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Mensualite with id " + id + " not found"));
            mensualiteRepository.delete(mensualiteEntity);
            log.info("delete() - Mensualite with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Mensualite. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findMensualiteById(id) != null;
    }
	
	@Override
	public void checkFields(MensualiteDTO mensualiteDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (mensualiteDTO.getId() == null) {
			throw new Exception("Attribute Id of mensualiteDTO should not be null !");
		}

		// Check Numero
		if (mensualiteDTO.getNumero() == null) {
			throw new Exception("Attribute Numero of mensualiteDTO should not be null !");
		}

		// Check Libelle
		if (mensualiteDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of mensualiteDTO should not be null !");
		}

		// Check DateDebut
		if (mensualiteDTO.getDateDebut() == null) {
			throw new Exception("Attribute DateDebut of mensualiteDTO should not be null !");
		}

		// Check DateFin
		if (mensualiteDTO.getDateFin() == null) {
			throw new Exception("Attribute DateFin of mensualiteDTO should not be null !");
		}

		// Check classeId
		if (mensualiteDTO.getClasseId() == null) {
			throw new Exception("Attribute classeId of mensualiteDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
