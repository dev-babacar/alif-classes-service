package net.atos.alif.mappers;

import net.atos.alif.dto.DeviseDTO;
import net.atos.alif.entities.DeviseEntity;
import org.mapstruct.Mapper;

/**
 * A interface that DeviseMapper
 */
@Mapper(componentModel = "spring")
public interface DeviseMapper {

	/**
	 * Convert a DeviseDTO object to a DeviseEntity one
 	 */
    DeviseEntity toEntity(DeviseDTO deviseDTO);

	/**
	 * Convert a DeviseEntity object to a DeviseDTO one
 	 */
    DeviseDTO fromEntity(DeviseEntity deviseEntity);

}
