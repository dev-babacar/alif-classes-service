package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.CompteUtilisateurDTO;
import net.atos.alif.dto.PersonneDTO;
import net.atos.alif.entities.CompteUtilisateurEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.CompteUtilisateurMapper;
import net.atos.alif.mappers.PersonneMapper;
import net.atos.alif.repository.CompteUtilisateurRepository;
import net.atos.alif.services.CompteUtilisateurService;
import net.atos.alif.services.PersonneService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link CompteUtilisateurService}
 */
@Slf4j
@Service
public class CompteUtilisateurServiceImpl implements CompteUtilisateurService {

    @Autowired
    private CompteUtilisateurRepository compteUtilisateurRepository;

    @Autowired
    private CompteUtilisateurMapper compteUtilisateurMapper;

    @Autowired
	private PersonneMapper personneMapper;

    @Autowired
	private PersonneService personneService;
	
    @Override
    public CompteUtilisateurDTO createCompteUtilisateur(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception {
        
		// CompteUtilisateurDTO object should not be null
		if (compteUtilisateurDTO == null) {
			throw new Exception("Failed to create CompteUtilisateur : provided CompteUtilisateurDTO is null !");
		} else {
            CompteUtilisateurEntity compteUtilisateurEntity = compteUtilisateurMapper.toEntity(compteUtilisateurDTO);

			// Control the object's fields
			checkFields(compteUtilisateurDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key PersonneEntity
			Long personneId = compteUtilisateurDTO.getPersonneId();
			PersonneDTO personneDTO = personneService.findPersonneById(personneId);
			if (personneDTO != null) {
				compteUtilisateurEntity.setPersonneEntity(personneMapper.toEntity(personneDTO));
			} else {
				throw new Exception(String.format("Failed to create CompteUtilisateurEntity : Personne with id %d not found !", personneId));
			}
			
			// Start user code
			
			// End user code

            CompteUtilisateurEntity createdCompteUtilisateurEntity = compteUtilisateurRepository.save(compteUtilisateurEntity);
            log.info("save() - CompteUtilisateur with id {} created successfully", createdCompteUtilisateurEntity.getId());

			// Start user code
			
			// End user code

            return compteUtilisateurMapper.fromEntity(createdCompteUtilisateurEntity);
        }
    }

    @Override
    public CompteUtilisateurDTO findCompteUtilisateurById(Long id) {
		if (id != null) {
			Optional<CompteUtilisateurEntity> optionalCompteUtilisateurEntity = compteUtilisateurRepository.findById(id);
			if (optionalCompteUtilisateurEntity.isPresent()) {
				return compteUtilisateurMapper.fromEntity(optionalCompteUtilisateurEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<CompteUtilisateurDTO> findAllCompteUtilisateurs() {
        List<CompteUtilisateurEntity> compteUtilisateurEntityList = compteUtilisateurRepository.findAll();
        List<CompteUtilisateurDTO> CompteUtilisateurDTOList = compteUtilisateurEntityList
                .stream()
                .map(compteUtilisateurMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} compteUtilisateurEntityList found", CompteUtilisateurDTOList.size());
        return CompteUtilisateurDTOList;
    }

    @Override
    public CompteUtilisateurDTO updateCompteUtilisateur(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception {

		// CompteUtilisateurDTO object should not be null
		if (compteUtilisateurDTO == null) {
			throw new Exception("Failed to update CompteUtilisateur : provided CompteUtilisateurDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(compteUtilisateurDTO);

            Long compteUtilisateurDTOId = compteUtilisateurDTO.getId();
            CompteUtilisateurEntity compteUtilisateurEntity = compteUtilisateurRepository.findById(compteUtilisateurDTOId).orElse(null);

            if (compteUtilisateurEntity == null) {
				throw new Exception(String.format("Failed to update CompteUtilisateur : CompteUtilisateur with id %d not found !", compteUtilisateurDTOId));
			} else {
				
				// Copy attributes
				compteUtilisateurEntity.setId(compteUtilisateurDTO.getId());
				compteUtilisateurEntity.setIdentifiant(compteUtilisateurDTO.getIdentifiant());
				compteUtilisateurEntity.setMdp(compteUtilisateurDTO.getMdp());
				compteUtilisateurEntity.setDateSuppression(compteUtilisateurDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key PersonneEntity
				Long personneId = compteUtilisateurDTO.getPersonneId();
				PersonneDTO personneDTO = personneService.findPersonneById(personneId);
				if (personneDTO != null) {
					compteUtilisateurEntity.setPersonneEntity(personneMapper.toEntity(personneDTO));
				} else {
					throw new Exception(String.format("Failed to update CompteUtilisateurEntity : Personne with id %d not found !", personneId));
				}

				// Start user code
				
				// End user code
                
                CompteUtilisateurEntity updatedCompteUtilisateurEntity = compteUtilisateurRepository.save(compteUtilisateurEntity);
                log.info("update() - CompteUtilisateurEntity with id {} updated successfully", updatedCompteUtilisateurEntity.getId());

				// Start user code
				
				// End user code

                return compteUtilisateurMapper.fromEntity(updatedCompteUtilisateurEntity);
            }
        }
    }

    @Override
    public void deleteCompteUtilisateur(Long id) {
        if (id != null) {
            CompteUtilisateurEntity compteUtilisateurEntity = compteUtilisateurRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("CompteUtilisateur with id " + id + " not found"));
            compteUtilisateurRepository.delete(compteUtilisateurEntity);
            log.info("delete() - CompteUtilisateur with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete CompteUtilisateur. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findCompteUtilisateurById(id) != null;
    }
	
	@Override
	public void checkFields(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (compteUtilisateurDTO.getId() == null) {
			throw new Exception("Attribute Id of compteUtilisateurDTO should not be null !");
		}

		// Check Identifiant
		if (compteUtilisateurDTO.getIdentifiant() == null) {
			throw new Exception("Attribute Identifiant of compteUtilisateurDTO should not be null !");
		}

		// Check Mdp
		if (compteUtilisateurDTO.getMdp() == null) {
			throw new Exception("Attribute Mdp of compteUtilisateurDTO should not be null !");
		}

		// Check personneId
		if (compteUtilisateurDTO.getPersonneId() == null) {
			throw new Exception("Attribute personneId of compteUtilisateurDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
