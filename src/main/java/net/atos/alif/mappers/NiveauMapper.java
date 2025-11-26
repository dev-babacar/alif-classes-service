package net.atos.alif.mappers;

import net.atos.alif.dto.NiveauDTO;
import net.atos.alif.entities.NiveauEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * A interface that NiveauMapper
 */
@Mapper(componentModel = "spring" , uses = {ClasseMapper.class})
public interface NiveauMapper {

	/**
	 * Convert a NiveauDTO object to a NiveauEntity one
 	 */
    NiveauEntity toEntity(NiveauDTO niveauDTO);

	/**
	 * Convert a NiveauEntity object to a NiveauDTO one
 	 */
	@Mapping(target = "classeList", source = "classeList")
    NiveauDTO fromEntity(NiveauEntity niveauEntity);

}
