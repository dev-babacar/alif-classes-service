package net.atos.alif.mappers;

import net.atos.alif.dto.PersonnelDTO;
import net.atos.alif.entities.PersonnelEntity;
import org.mapstruct.Mapper;

/**
 * A interface that PersonnelMapper
 */
@Mapper(componentModel = "spring")
public interface PersonnelMapper {

	/**
	 * Convert a PersonnelDTO object to a PersonnelEntity one
 	 */
    PersonnelEntity toEntity(PersonnelDTO personnelDTO);

	/**
	 * Convert a PersonnelEntity object to a PersonnelDTO one
 	 */
    PersonnelDTO fromEntity(PersonnelEntity personnelEntity);

}
