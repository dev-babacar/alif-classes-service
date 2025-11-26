package net.atos.alif.mappers;

import net.atos.alif.dto.TypeTestDTO;
import net.atos.alif.entities.TypeTestEntity;
import org.mapstruct.Mapper;

/**
 * A interface that TypeTestMapper
 */
@Mapper(componentModel = "spring")
public interface TypeTestMapper {

	/**
	 * Convert a TypeTestDTO object to a TypeTestEntity one
 	 */
    TypeTestEntity toEntity(TypeTestDTO typeTestDTO);

	/**
	 * Convert a TypeTestEntity object to a TypeTestDTO one
 	 */
    TypeTestDTO fromEntity(TypeTestEntity typeTestEntity);

}
