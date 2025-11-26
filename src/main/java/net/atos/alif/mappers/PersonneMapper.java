package net.atos.alif.mappers;

import net.atos.alif.dto.PersonneDTO;
import net.atos.alif.entities.PersonneEntity;
import org.mapstruct.Mapper;

/**
 * A interface that PersonneMapper
 */
@Mapper(componentModel = "spring")
public interface PersonneMapper {

	/**
	 * Convert a PersonneDTO object to a PersonneEntity one
 	 */
    PersonneEntity toEntity(PersonneDTO personneDTO);

	/**
	 * Convert a PersonneEntity object to a PersonneDTO one
 	 */
    PersonneDTO fromEntity(PersonneEntity personneEntity);

}
