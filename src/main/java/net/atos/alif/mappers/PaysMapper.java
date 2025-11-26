package net.atos.alif.mappers;

import net.atos.alif.dto.PaysDTO;
import net.atos.alif.entities.PaysEntity;
import org.mapstruct.Mapper;

/**
 * A interface that PaysMapper
 */
@Mapper(componentModel = "spring")
public interface PaysMapper {

	/**
	 * Convert a PaysDTO object to a PaysEntity one
 	 */
    PaysEntity toEntity(PaysDTO paysDTO);

	/**
	 * Convert a PaysEntity object to a PaysDTO one
 	 */
    PaysDTO fromEntity(PaysEntity paysEntity);

}
