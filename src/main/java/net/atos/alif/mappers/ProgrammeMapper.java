package net.atos.alif.mappers;

import net.atos.alif.dto.ProgrammeDTO;
import net.atos.alif.entities.ProgrammeEntity;
import org.mapstruct.Mapper;

/**
 * A interface that ProgrammeMapper
 */
@Mapper(componentModel = "spring")
public interface ProgrammeMapper {

	/**
	 * Convert a ProgrammeDTO object to a ProgrammeEntity one
 	 */
    ProgrammeEntity toEntity(ProgrammeDTO programmeDTO);

	/**
	 * Convert a ProgrammeEntity object to a ProgrammeDTO one
 	 */
    ProgrammeDTO fromEntity(ProgrammeEntity programmeEntity);

}
