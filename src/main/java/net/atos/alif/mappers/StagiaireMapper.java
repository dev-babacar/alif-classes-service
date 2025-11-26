package net.atos.alif.mappers;

import net.atos.alif.dto.StagiaireDTO;
import net.atos.alif.entities.StagiaireEntity;
import org.mapstruct.Mapper;

/**
 * A interface that StagiaireMapper
 */
@Mapper(componentModel = "spring")
public interface StagiaireMapper {

	/**
	 * Convert a StagiaireDTO object to a StagiaireEntity one
 	 */
    StagiaireEntity toEntity(StagiaireDTO stagiaireDTO);

	/**
	 * Convert a StagiaireEntity object to a StagiaireDTO one
 	 */
    StagiaireDTO fromEntity(StagiaireEntity stagiaireEntity);

}
