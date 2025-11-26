package net.atos.alif.mappers;

import net.atos.alif.dto.NiveauTypeTestDTO;
import net.atos.alif.entities.NiveauTypeTestEntity;
import org.mapstruct.Mapper;

/**
 * A interface that NiveauTypeTestMapper
 */
@Mapper(componentModel = "spring")
public interface NiveauTypeTestMapper {

	/**
	 * Convert a NiveauTypeTestDTO object to a NiveauTypeTestEntity one
 	 */
    NiveauTypeTestEntity toEntity(NiveauTypeTestDTO niveauTypeTestDTO);

	/**
	 * Convert a NiveauTypeTestEntity object to a NiveauTypeTestDTO one
 	 */
    NiveauTypeTestDTO fromEntity(NiveauTypeTestEntity niveauTypeTestEntity);

}
