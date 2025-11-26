package net.atos.alif.mappers;

import net.atos.alif.dto.FormateurDTO;
import net.atos.alif.entities.FormateurEntity;
import org.mapstruct.Mapper;

/**
 * A interface that FormateurMapper
 */
@Mapper(componentModel = "spring")
public interface FormateurMapper {

	/**
	 * Convert a FormateurDTO object to a FormateurEntity one
 	 */
    FormateurEntity toEntity(FormateurDTO formateurDTO);

	/**
	 * Convert a FormateurEntity object to a FormateurDTO one
 	 */
    FormateurDTO fromEntity(FormateurEntity formateurEntity);

}
