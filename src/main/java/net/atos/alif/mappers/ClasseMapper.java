package net.atos.alif.mappers;

import net.atos.alif.dto.ClasseDTO;
import net.atos.alif.entities.ClasseEntity;
import net.atos.alif.entities.FormateurEntity;
import net.atos.alif.entities.NiveauEntity;
import net.atos.alif.mappers.ClasseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * A interface that ClasseMapper
 */
@Mapper(componentModel = "spring" , uses = FormateurMapper.class)
public interface ClasseMapper {

	/**
	 * Convert a ClasseDTO object to a ClasseEntity one
 	 */
	//@Mapping(source = "formateurId", target = "formateurEntity")
	//@Mapping(source = "formateurEntity.id", target = "")
	@Mapping(source = "formateurId", target = "formateurEntity", qualifiedByName = "mapFormateur")
	@Mapping(source = "niveauId", target = "niveauEntity", qualifiedByName = "mapNiveau")
	@Mapping(source = "classeId", target = "id")
    ClasseEntity toEntity(ClasseDTO classeDTO);

	/**
	 * Convert a ClasseEntity object to a ClasseDTO one
 	 */
	//@Mapping(source = "formateurEntity.id", target = "formateurId")
	@Mapping(source = "formateurEntity.id", target = "formateurId")
	@Mapping(source = "niveauEntity.id", target = "niveauId")
	@Mapping(source = "id", target = "classeId")
    ClasseDTO fromEntity(ClasseEntity classeEntity);

	// cette méthode est pour le mapping formateurId -> FormateurEntity
	@Named("mapFormateur")
	default FormateurEntity map(Long formateurId) {
		if (formateurId == null) {
			return null;
		}
		FormateurEntity formateur = new FormateurEntity();
		formateur.setId(formateurId);
		return formateur;
	}

	default Long map(FormateurEntity formateurEntity) {
		return formateurEntity != null ? formateurEntity.getId() : null;
	}

	@Named("mapNiveau")
	default NiveauEntity mapNiveau(Long niveauId) {
		if (niveauId == null) return null;
		NiveauEntity n = new NiveauEntity();
		n.setId(niveauId);
		return n;
	}


}
