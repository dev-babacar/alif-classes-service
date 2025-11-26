package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ClasseDTO;
import net.atos.alif.dto.ClasseDTO;
import net.atos.alif.dto.NiveauDTO;
import net.atos.alif.dto.StagiaireDTO;
import net.atos.alif.dto.FormateurDTO;
import net.atos.alif.clients.dto.ClassePersonnaliseeDTO;
import net.atos.alif.entities.ClasseEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ClasseMapper;
import net.atos.alif.mappers.NiveauMapper;
import net.atos.alif.mappers.StagiaireMapper;
import net.atos.alif.mappers.FormateurMapper;
import net.atos.alif.repository.ClasseRepository;
import net.atos.alif.services.ClasseService;
import net.atos.alif.services.ClasseService;
import net.atos.alif.services.NiveauService;
import net.atos.alif.services.StagiaireService;
import net.atos.alif.services.FormateurService;
import net.atos.alif.clients.ClassePersonnaliseeFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ClasseService}
 */
@Slf4j
@Service
public class ClasseServiceImpl implements ClasseService {

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private ClasseMapper classeMapper;

    @Autowired
	private NiveauMapper niveauMapper;

	@Autowired
	private StagiaireMapper stagiaireMapper;

	@Autowired
	private FormateurMapper formateurMapper;

    @Autowired
	private ClasseService classeService;

	@Autowired
	private NiveauService niveauService;

	@Autowired
	private StagiaireService stagiaireService;

	@Autowired
	private FormateurService formateurService;

	@Autowired
	private ClassePersonnaliseeFeignClient classePersonnaliseeFeignClient;

    @Override
    public ClasseDTO createClasse(ClasseDTO classeDTO) throws Exception {

		// ClasseDTO object should not be null
		if (classeDTO == null) {
			throw new Exception("Failed to create Classe : provided ClasseDTO is null !");
		} else {
            ClasseEntity classeEntity = classeMapper.toEntity(classeDTO);

			// Control the object's fields
			checkFields(classeDTO);

			// From template : service-impl-control-non-feign-client-01-template-java.tpl
			// Set optional foreign key ClasseEntity
			ClasseDTO classeDTOClassePrecedente = classeService.findClasseById(classeDTO.getClasseId());
			if (classeDTOClassePrecedente != null) {
				classeEntity.setClassePrecedenteEntity(classeMapper.toEntity(classeDTOClassePrecedente));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key NiveauEntity
			Long niveauId = classeDTO.getNiveauId();
			NiveauDTO niveauDTO = niveauService.findNiveauById(niveauId);
			if (niveauDTO != null) {
				classeEntity.setNiveauEntity(niveauMapper.toEntity(niveauDTO));
			} else {
				throw new Exception(String.format("Failed to create ClasseEntity : Niveau with id %d not found !", niveauId));
			}

			// From template : service-impl-control-non-feign-client-01-template-java.tpl
			// Set optional foreign key StagiaireEntity
			StagiaireDTO stagiaireDTO = stagiaireService.findStagiaireById(classeDTO.getStagiaireId());
			if (stagiaireDTO != null) {
				classeEntity.setStagiaireEntity(stagiaireMapper.toEntity(stagiaireDTO));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key FormateurEntity
			Long formateurId = classeDTO.getFormateurId();
			FormateurDTO formateurDTO = formateurService.findFormateurById(formateurId);
			if (formateurDTO != null) {
				classeEntity.setFormateurEntity(formateurMapper.toEntity(formateurDTO));
			} else {
				throw new Exception(String.format("Failed to create ClasseEntity : Formateur with id %d not found !", formateurId));
			}

			// From template : service-impl-control-feign-client-01-template-java.tpl
			// Set optional foreign key ClassePersonnaliseeEntity
			ClassePersonnaliseeDTO classePersonnaliseeDTO = null;
			if (classePersonnaliseeFeignClient != null) {
				Long classePersonnaliseeId = classeDTO.getClassePersonnaliseeId();

				if(classePersonnaliseeId != null){
					try{
						classePersonnaliseeDTO = classePersonnaliseeFeignClient.findClassePersonnaliseeById(classePersonnaliseeId).getBody();
						if(classePersonnaliseeDTO != null){
							classeEntity.setClassePersonnaliseeId(classePersonnaliseeId);
						}
					} catch (Exception e) {
						log.warn("Unable to fetch ClassePersonnalisee with ID {}: {}", classePersonnaliseeId, e.getMessage());
					}
				}


				/*classePersonnaliseeDTO = classePersonnaliseeFeignClient.findClassePersonnaliseeById(classePersonnaliseeId).getBody();
				if (classePersonnaliseeDTO != null) {
					classeEntity.setClassePersonnaliseeId(classePersonnaliseeId);
				}*/
			}

			// Start user code

			// End user code

            ClasseEntity createdClasseEntity = classeRepository.save(classeEntity);
            log.info("save() - Classe with id {} created successfully", createdClasseEntity.getId());

			// Start user code

			// End user code

            return classeMapper.fromEntity(createdClasseEntity);
        }
    }

    @Override
    public ClasseDTO findClasseById(Long id) {
		if (id != null) {
			Optional<ClasseEntity> optionalClasseEntity = classeRepository.findById(id);
			if (optionalClasseEntity.isPresent()) {
				ClasseDTO classeDTO = classeMapper.fromEntity(optionalClasseEntity.get());
				classeDTO.setNiveauId(optionalClasseEntity.get().getNiveauEntity().getId());
				return classeDTO;
			}
		}
		return null;
    }

    @Override
    public List<ClasseDTO> findAllClasses() {
        List<ClasseEntity> classeEntityList = classeRepository.findAll();
		log.info("findAllCandidats() - Found {} Candidat ", classeEntityList.size());

		List<ClasseDTO> classeDTOList = new ArrayList<>();
		for (ClasseEntity classe : classeEntityList) {
			ClasseDTO classeDTO = findClasseById(classe.getId());
			classeDTOList.add(classeDTO);
		}
        return classeDTOList;
    }

    @Override
    public ClasseDTO updateClasse(ClasseDTO classeDTO) throws Exception {

		// ClasseDTO object should not be null
		if (classeDTO == null) {
			throw new Exception("Failed to update Classe : provided ClasseDTO is null !");
		} else {

			// Control the object's fields
			checkFields(classeDTO);

            Long classeDTOId = classeDTO.getId();
            ClasseEntity classeEntity = classeRepository.findById(classeDTOId).orElse(null);

            if (classeEntity == null) {
				throw new Exception(String.format("Failed to update Classe : Classe with id %d not found !", classeDTOId));
			} else {

				// Copy attributes
				classeEntity.setId(classeDTO.getId());
				classeEntity.setCode(classeDTO.getCode());
				classeEntity.setDateDebut(classeDTO.getDateDebut());
				classeEntity.setDateFin(classeDTO.getDateFin());
				classeEntity.setStatut(classeDTO.getStatut());
				classeEntity.setMode(classeDTO.getMode());
				classeEntity.setDateSuppression(classeDTO.getDateSuppression());
				//classeEntity.setSeanceList(classeDTO.getSeanceList());
				//classeEntity.setMensualiteList(classeDTO.getMensualiteList());
				//classeEntity.setClasseList(classeDTO.getClasseList());


				// From template : service-impl-control-non-feign-client-01-template-java.tpl
				// Set optional foreign key ClasseEntity
				ClasseDTO classeDTOClassePrecedente = classeService.findClasseById(classeDTO.getClasseId());
				if (classeDTOClassePrecedente != null) {
					classeEntity.setClassePrecedenteEntity(classeMapper.toEntity(classeDTOClassePrecedente));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key NiveauEntity
				Long niveauId = classeDTO.getNiveauId();
				NiveauDTO niveauDTO = niveauService.findNiveauById(niveauId);
				if (niveauDTO != null) {
					classeEntity.setNiveauEntity(niveauMapper.toEntity(niveauDTO));
				} else {
					throw new Exception(String.format("Failed to update ClasseEntity : Niveau with id %d not found !", niveauId));
				}

				// From template : service-impl-control-non-feign-client-01-template-java.tpl
				// Set optional foreign key StagiaireEntity
				StagiaireDTO stagiaireDTO = stagiaireService.findStagiaireById(classeDTO.getStagiaireId());
				if (stagiaireDTO != null) {
					classeEntity.setStagiaireEntity(stagiaireMapper.toEntity(stagiaireDTO));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key FormateurEntity
				Long formateurId = classeDTO.getFormateurId();
				FormateurDTO formateurDTO = formateurService.findFormateurById(formateurId);
				if (formateurDTO != null) {
					classeEntity.setFormateurEntity(formateurMapper.toEntity(formateurDTO));
				} else {
					throw new Exception(String.format("Failed to update ClasseEntity : Formateur with id %d not found !", formateurId));
				}

				// From template : service-impl-control-feign-client-01-template-java.tpl
				// Set optional foreign key ClassePersonnaliseeEntity
				ClassePersonnaliseeDTO classePersonnaliseeDTO = null;
				if (classePersonnaliseeFeignClient != null) {
					Long classePersonnaliseeId = classeDTO.getClassePersonnaliseeId();
					classePersonnaliseeDTO = classePersonnaliseeFeignClient.findClassePersonnaliseeById(classePersonnaliseeId).getBody();
					if (classePersonnaliseeDTO != null) {
						classeEntity.setClassePersonnaliseeId(classePersonnaliseeId);
					}
				}

				// Start user code

				// End user code

                ClasseEntity updatedClasseEntity = classeRepository.save(classeEntity);
                log.info("update() - ClasseEntity with id {} updated successfully", updatedClasseEntity.getId());

				// Start user code

				// End user code

                return classeMapper.fromEntity(updatedClasseEntity);
            }
        }
    }

    @Override
    public void deleteClasse(Long id) {
        if (id != null) {
            ClasseEntity classeEntity = classeRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Classe with id " + id + " not found"));
            classeRepository.delete(classeEntity);
            log.info("delete() - Classe with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Classe. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findClasseById(id) != null;
    }

	@Override
	public void checkFields(ClasseDTO classeDTO) throws Exception {

		// Check all the mandatory fields should be set

		// Check Id
		if (classeDTO.getId() == null) {
			throw new Exception("Attribute Id of classeDTO should not be null !");
		}

		// Check Code
		if (classeDTO.getCode() == null) {
			throw new Exception("Attribute Code of classeDTO should not be null !");
		}

		// Check Statut
		if (classeDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of classeDTO should not be null !");
		}

		// Check Mode
		if (classeDTO.getMode() == null) {
			throw new Exception("Attribute Mode of classeDTO should not be null !");
		}

		// Check niveauId
		if (classeDTO.getNiveauId() == null) {
			throw new Exception("Attribute niveauId of classeDTO should not be null !");
		}

		// Check formateurId
		if (classeDTO.getFormateurId() == null) {
			throw new Exception("Attribute formateurId of classeDTO should not be null !");
		}

		// TODO Check all the unique values
	}
}
