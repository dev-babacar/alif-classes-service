package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.PersonneDTO;

import net.atos.alif.entities.PersonneEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.PersonneMapper;

import net.atos.alif.repository.PersonneRepository;
import net.atos.alif.services.PersonneService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link PersonneService}
 */
@Slf4j
@Service
public class PersonneServiceImpl implements PersonneService {

    @Autowired
    private PersonneRepository personneRepository;

    @Autowired
    private PersonneMapper personneMapper;

    @Override
    public PersonneDTO createPersonne(PersonneDTO personneDTO) throws Exception {
        
		// PersonneDTO object should not be null
		if (personneDTO == null) {
			throw new Exception("Failed to create Personne : provided PersonneDTO is null !");
		} else {
            PersonneEntity personneEntity = personneMapper.toEntity(personneDTO);

			// Control the object's fields
			checkFields(personneDTO);
			
			// Start user code
			
			// End user code

            PersonneEntity createdPersonneEntity = personneRepository.save(personneEntity);
            log.info("save() - Personne with id {} created successfully", createdPersonneEntity.getId());

			// Start user code
			
			// End user code

            return personneMapper.fromEntity(createdPersonneEntity);
        }
    }

    @Override
    public PersonneDTO findPersonneById(Long id) {
		if (id != null) {
			Optional<PersonneEntity> optionalPersonneEntity = personneRepository.findById(id);
			if (optionalPersonneEntity.isPresent()) {
				return personneMapper.fromEntity(optionalPersonneEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<PersonneDTO> findAllPersonnes() {
        List<PersonneEntity> personneEntityList = personneRepository.findAll();
        List<PersonneDTO> PersonneDTOList = personneEntityList
                .stream()
                .map(personneMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} personneEntityList found", PersonneDTOList.size());
        return PersonneDTOList;
    }

    @Override
    public PersonneDTO updatePersonne(PersonneDTO personneDTO) throws Exception {

		// PersonneDTO object should not be null
		if (personneDTO == null) {
			throw new Exception("Failed to update Personne : provided PersonneDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(personneDTO);

            Long personneDTOId = personneDTO.getId();
            PersonneEntity personneEntity = personneRepository.findById(personneDTOId).orElse(null);

            if (personneEntity == null) {
				throw new Exception(String.format("Failed to update Personne : Personne with id %d not found !", personneDTOId));
			} else {
				
				// Copy attributes
				personneEntity.setId(personneDTO.getId());
				personneEntity.setNom(personneDTO.getNom());
				personneEntity.setPrenom(personneDTO.getPrenom());
				personneEntity.setAdresse(personneDTO.getAdresse());
				personneEntity.setEmailPrincipal(personneDTO.getEmailPrincipal());
				personneEntity.setEmailSecondaire(personneDTO.getEmailSecondaire());
				personneEntity.setTelephonePrincipal(personneDTO.getTelephonePrincipal());
				personneEntity.setTelephoneSecondaire(personneDTO.getTelephoneSecondaire());
				personneEntity.setDateNaissance(personneDTO.getDateNaissance());
				personneEntity.setNumeroWhatsapp(personneDTO.getNumeroWhatsapp());
				personneEntity.setSexe(personneDTO.getSexe());
				personneEntity.setDateSuppression(personneDTO.getDateSuppression());
				//personneEntity.setCompetencePersonneList(personneDTO.getCompetencePersonneList());
				//personneEntity.setCompteUtilisateurList(personneDTO.getCompteUtilisateurList());

				
				// Start user code
				
				// End user code
                
                PersonneEntity updatedPersonneEntity = personneRepository.save(personneEntity);
                log.info("update() - PersonneEntity with id {} updated successfully", updatedPersonneEntity.getId());

				// Start user code
				
				// End user code

                return personneMapper.fromEntity(updatedPersonneEntity);
            }
        }
    }

    @Override
    public void deletePersonne(Long id) {
        if (id != null) {
            PersonneEntity personneEntity = personneRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Personne with id " + id + " not found"));
            personneRepository.delete(personneEntity);
            log.info("delete() - Personne with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Personne. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findPersonneById(id) != null;
    }
	
	@Override
	public void checkFields(PersonneDTO personneDTO) throws Exception {

		// Check all the mandatory fields should be set
		
		// Check Id
//		/*if (personneDTO.getId() == null) {
//			throw new Exception("Attribute Id of personneDTO should not be null !");
//		}*/

		// Check Nom
		if (personneDTO.getNom() == null) {
			throw new Exception("Attribute Nom of personneDTO should not be null !");
		}

		// Check Prenom
		if (personneDTO.getPrenom() == null) {
			throw new Exception("Attribute Prenom of personneDTO should not be null !");
		}

		// Check EmailPrincipal
		if (personneDTO.getEmailPrincipal() == null) {
			throw new Exception("Attribute EmailPrincipal of personneDTO should not be null !");
		}

		// Check TelephonePrincipal
		if (personneDTO.getTelephonePrincipal() == null) {
			throw new Exception("Attribute TelephonePrincipal of personneDTO should not be null !");
		}

		// Check DateNaissance
		if (personneDTO.getDateNaissance() == null) {
			throw new Exception("Attribute DateNaissance of personneDTO should not be null !");
		}

		// Check NumeroWhatsapp
		if (personneDTO.getNumeroWhatsapp() == null) {
			throw new Exception("Attribute NumeroWhatsapp of personneDTO should not be null !");
		}

		// Check Sexe
		if (personneDTO.getSexe() == null) {
			throw new Exception("Attribute Sexe of personneDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}

	// Start user code
	/*@Override
	public List<PersonneDTO> findPersonneByNomPrenom(
			Optional<String> nom,
			Optional<String> prenom) {
		List<PersonneEntity> personneEntityList = null;
		List<PersonneDTO> PersonneDTOList = null;

		if (nom.isEmpty() && prenom.isEmpty()){
			personneEntityList = personneRepository.findAll();
			 PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		} else if (nom.isPresent() && prenom.isEmpty()){
			personneEntityList = personneRepository.findPersonneByNom(String.valueOf(nom));
			 PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		}else if (nom.isEmpty() && prenom.isPresent()){
			personneEntityList = personneRepository.findPersonneByPrenom(String.valueOf(prenom));
			 PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		}else if(nom.isPresent() && prenom.isPresent()){
			personneEntityList = personneRepository.findPersonneByNomAndPrenom(String.valueOf(nom),String.valueOf(prenom));
			 PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		}
		return PersonneDTOList;
	}*/

	@Override
	public List<PersonneDTO> findPersonneByDateNaissance(String dateNaissance) {

		if (dateNaissance == null){
			return null;
		}
		List<PersonneDTO> PersonneDTOList = null;
		boolean isParseSuccessful = true;
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		try{
		Date filterDate1 = dateFormat.parse(dateNaissance);

		List<PersonneEntity> personneEntityList =
				personneRepository.findPersonneByDateNaissance(filterDate1);
			/*if (personneEntityList.isEmpty()) {
				log.error("Date de naissance invalide ou n'existe pas");
				return null;
			}*/
		 PersonneDTOList = personneEntityList
				.stream()
				.map(personneMapper::fromEntity)
				.collect(Collectors.toList());
		} catch (ParseException e) {
			return null;
			//System.out.println("Erreur de parsing : " + e.getMessage());
			//isParseSuccessful = false;

		}
		if (isParseSuccessful) {
			// Faire quelque chose si le parsing réussit
			return PersonneDTOList;
		} else {
			// Faire quelque chose si le parsing échoue
			return null;
		}
	}

	@Override
	public List<PersonneDTO> findPersonneByNom(String nom) {

		if (nom == null){
			return null;
		}
		List<PersonneDTO> PersonneDTOList = new ArrayList<>();
		List<PersonneEntity> personneEntityList =
				personneRepository.findPersonneByNomIgnoreCase(nom);
		if (personneEntityList == null) {
			log.error("nom invalide ou n'existe pas");
			return null;
		}
		PersonneDTOList = personneEntityList
				.stream()
				.map(personneMapper::fromEntity)
				.collect(Collectors.toList());
		return PersonneDTOList;
	}

	@Override
	public List<PersonneDTO> findPersonneByPrenom(String prenom) {
		if (prenom == null){
			return null;
		}
		List<PersonneDTO> PersonneDTOList = new ArrayList<>();
		List<PersonneEntity> personneEntityList =
				personneRepository.findPersonneByPrenomIgnoreCase(prenom);
		if (personneEntityList == null) {
			log.error("prenom invalide ou n'existe pas");
			return null;
		}
		PersonneDTOList = personneEntityList
				.stream()
				.map(personneMapper::fromEntity)
				.collect(Collectors.toList());
		return PersonneDTOList;
	}

	@Override
	public List<PersonneDTO> findPersonneByNomPrenom(
			String nom,
			String prenom) {
		List<PersonneEntity> personneEntityList = new ArrayList<>();
		List<PersonneDTO> PersonneDTOList = null;

		if (!StringUtils.hasLength(nom) && !StringUtils.hasLength(prenom)){
			personneEntityList = personneRepository.findAll();
			PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		} else if (StringUtils.hasLength(nom) && !StringUtils.hasLength(prenom)){
			personneEntityList = personneRepository.findPersonneByNomIgnoreCase(nom);
			PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		}else if (!StringUtils.hasLength(nom) && StringUtils.hasLength(prenom)){
			personneEntityList = personneRepository.findPersonneByPrenomIgnoreCase(prenom);
			PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		}else if(StringUtils.hasLength(nom) && StringUtils.hasLength(prenom)){
			personneEntityList = personneRepository.findPersonneByNomAndPrenom(nom,prenom);
			PersonneDTOList = personneEntityList
					.stream()
					.map(personneMapper::fromEntity)
					.collect(Collectors.toList());
		}
		return PersonneDTOList;
	}
	// end user code
}
