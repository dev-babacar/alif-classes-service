package net.atos.alif.mappers;

import net.atos.alif.dto.CompteUtilisateurDTO;
import net.atos.alif.entities.CompteUtilisateurEntity;
import org.mapstruct.Mapper;

/**
 * A interface that CompteUtilisateurMapper
 */
@Mapper(componentModel = "spring")
public interface CompteUtilisateurMapper {

	/**
	 * Convert a CompteUtilisateurDTO object to a CompteUtilisateurEntity one
 	 */
    CompteUtilisateurEntity toEntity(CompteUtilisateurDTO compteUtilisateurDTO);

	/**
	 * Convert a CompteUtilisateurEntity object to a CompteUtilisateurDTO one
 	 */
    CompteUtilisateurDTO fromEntity(CompteUtilisateurEntity compteUtilisateurEntity);

}
