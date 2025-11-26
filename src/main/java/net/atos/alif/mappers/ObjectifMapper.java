package net.atos.alif.mappers;

import net.atos.alif.dto.ObjectifDTO;
import net.atos.alif.entities.ObjectifEntity;
import org.mapstruct.Mapper;

/**
 * A interface that ObjectifMapper
 */
@Mapper(componentModel = "spring")
public interface ObjectifMapper {

	/**
	 * Convert a ObjectifDTO object to a ObjectifEntity one
 	 */
    ObjectifEntity toEntity(ObjectifDTO objectifDTO);

	/**
	 * Convert a ObjectifEntity object to a ObjectifDTO one
 	 */
    ObjectifDTO fromEntity(ObjectifEntity objectifEntity);

}
