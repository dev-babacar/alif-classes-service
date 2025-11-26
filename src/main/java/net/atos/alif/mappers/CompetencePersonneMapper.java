package net.atos.alif.mappers;

import net.atos.alif.dto.CompetencePersonneDTO;
import net.atos.alif.entities.CompetencePersonneEntity;
import org.mapstruct.Mapper;

/**
 * A interface that CompetencePersonneMapper
 */
@Mapper(componentModel = "spring")
public interface CompetencePersonneMapper {

	/**
	 * Convert a CompetencePersonneDTO object to a CompetencePersonneEntity one
 	 */
    CompetencePersonneEntity toEntity(CompetencePersonneDTO competencePersonneDTO);

	/**
	 * Convert a CompetencePersonneEntity object to a CompetencePersonneDTO one
 	 */
    CompetencePersonneDTO fromEntity(CompetencePersonneEntity competencePersonneEntity);

}
