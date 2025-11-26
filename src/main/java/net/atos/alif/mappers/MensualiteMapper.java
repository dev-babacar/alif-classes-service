package net.atos.alif.mappers;

import net.atos.alif.dto.MensualiteDTO;
import net.atos.alif.entities.MensualiteEntity;
import org.mapstruct.Mapper;

/**
 * A interface that MensualiteMapper
 */
@Mapper(componentModel = "spring")
public interface MensualiteMapper {

	/**
	 * Convert a MensualiteDTO object to a MensualiteEntity one
 	 */
    MensualiteEntity toEntity(MensualiteDTO mensualiteDTO);

	/**
	 * Convert a MensualiteEntity object to a MensualiteDTO one
 	 */
    MensualiteDTO fromEntity(MensualiteEntity mensualiteEntity);

}
