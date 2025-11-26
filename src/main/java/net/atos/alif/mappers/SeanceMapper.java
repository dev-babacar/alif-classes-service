package net.atos.alif.mappers;

import net.atos.alif.dto.SeanceDTO;
import net.atos.alif.entities.SeanceEntity;
import org.mapstruct.Mapper;

/**
 * A interface that SeanceMapper
 */
@Mapper(componentModel = "spring")
public interface SeanceMapper {

	/**
	 * Convert a SeanceDTO object to a SeanceEntity one
 	 */
    SeanceEntity toEntity(SeanceDTO seanceDTO);

	/**
	 * Convert a SeanceEntity object to a SeanceDTO one
 	 */
    SeanceDTO fromEntity(SeanceEntity seanceEntity);

}
