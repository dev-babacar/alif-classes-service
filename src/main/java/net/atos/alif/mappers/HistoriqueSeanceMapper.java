package net.atos.alif.mappers;

import net.atos.alif.dto.HistoriqueSeanceDTO;
import net.atos.alif.entities.HistoriqueSeanceEntity;
import org.mapstruct.Mapper;

/**
 * A interface that HistoriqueSeanceMapper
 */
@Mapper(componentModel = "spring")
public interface HistoriqueSeanceMapper {

	/**
	 * Convert a HistoriqueSeanceDTO object to a HistoriqueSeanceEntity one
 	 */
    HistoriqueSeanceEntity toEntity(HistoriqueSeanceDTO historiqueSeanceDTO);

	/**
	 * Convert a HistoriqueSeanceEntity object to a HistoriqueSeanceDTO one
 	 */
    HistoriqueSeanceDTO fromEntity(HistoriqueSeanceEntity historiqueSeanceEntity);

}
