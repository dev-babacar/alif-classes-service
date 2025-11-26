package net.atos.alif.mappers;

import net.atos.alif.dto.CompetenceDTO;
import net.atos.alif.entities.CompetenceEntity;
import org.mapstruct.Mapper;

/**
 * A interface that CompetenceMapper
 */
@Mapper(componentModel = "spring")
public interface CompetenceMapper {

	/**
	 * Convert a CompetenceDTO object to a CompetenceEntity one
 	 */
    CompetenceEntity toEntity(CompetenceDTO competenceDTO);

	/**
	 * Convert a CompetenceEntity object to a CompetenceDTO one
 	 */
    CompetenceDTO fromEntity(CompetenceEntity competenceEntity);

}
