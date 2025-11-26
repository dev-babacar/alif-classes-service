package net.atos.alif.mappers;

import net.atos.alif.dto.SupportDTO;
import net.atos.alif.entities.SupportEntity;
import org.mapstruct.Mapper;

/**
 * A interface that SupportMapper
 */
@Mapper(componentModel = "spring")
public interface SupportMapper {

	/**
	 * Convert a SupportDTO object to a SupportEntity one
 	 */
    SupportEntity toEntity(SupportDTO supportDTO);

	/**
	 * Convert a SupportEntity object to a SupportDTO one
 	 */
    SupportDTO fromEntity(SupportEntity supportEntity);

}
