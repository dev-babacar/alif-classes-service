package net.atos.alif.mappers;

import net.atos.alif.dto.EvaluateurDTO;
import net.atos.alif.entities.EvaluateurEntity;
import org.mapstruct.Mapper;

/**
 * A interface that EvaluateurMapper
 */
@Mapper(componentModel = "spring")
public interface EvaluateurMapper {

	/**
	 * Convert a EvaluateurDTO object to a EvaluateurEntity one
 	 */
    EvaluateurEntity toEntity(EvaluateurDTO evaluateurDTO);

	/**
	 * Convert a EvaluateurEntity object to a EvaluateurDTO one
 	 */
    EvaluateurDTO fromEntity(EvaluateurEntity evaluateurEntity);

}
