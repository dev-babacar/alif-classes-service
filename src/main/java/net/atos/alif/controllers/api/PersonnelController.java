package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.PersonnelDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface PersonnelController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create PersonnelDTO", description = "Create a new PersonnelDTO", tags = "PersonnelDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created PersonnelDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonnelDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/personnel")
    ResponseEntity<PersonnelDTO> createPersonnel(@RequestBody PersonnelDTO personnelDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update PersonnelDTO", description = "Update a PersonnelDTO with new values", tags = "PersonnelDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a PersonnelDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonnelDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/personnel")
    ResponseEntity<PersonnelDTO> updatePersonnel(@RequestBody PersonnelDTO personnelDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all PersonnelDTOs", description = "Get a list of PersonnelDTOs", tags = "PersonnelDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of PersonnelDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonnelDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PersonnelDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personnel")
    ResponseEntity<List<PersonnelDTO>> findAllPersonnels();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a PersonnelDTO", description = "Get a PersonnelDTO with a given id", tags = "PersonnelDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a PersonnelDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonnelDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PersonnelDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personnel/{id}")
    ResponseEntity<PersonnelDTO> findPersonnelById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a PersonnelDTO", description = "Delete a PersonnelDTO with a given id", tags = "PersonnelDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a PersonnelDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonnelDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PersonnelDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/personnel/{id}")
    void deletePersonnel(@PathVariable Long id);
}
