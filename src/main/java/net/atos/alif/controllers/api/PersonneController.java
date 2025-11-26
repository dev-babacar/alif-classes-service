package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.PersonneDTO;

import java.util.List;
import java.util.Optional;

import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface PersonneController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create PersonneDTO", description = "Create a new PersonneDTO", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created PersonneDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/personne")
    ResponseEntity<PersonneDTO> createPersonne(@RequestBody PersonneDTO personneDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update PersonneDTO", description = "Update a PersonneDTO with new values", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a PersonneDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/personne")
    ResponseEntity<PersonneDTO> updatePersonne(@RequestBody PersonneDTO personneDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all PersonneDTOs", description = "Get a list of PersonneDTOs", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of PersonneDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PersonneDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personne")
    ResponseEntity<List<PersonneDTO>> findAllPersonnes();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a PersonneDTO", description = "Get a PersonneDTO with a given id", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a PersonneDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PersonneDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personne/{id}")
    ResponseEntity<PersonneDTO> findPersonneById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a PersonneDTO", description = "Delete a PersonneDTO with a given id", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a PersonneDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PersonneDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/personne/{id}")
    void deletePersonne(@PathVariable Long id);

    // Start user code
    @Operation(summary = "Get list of PersonneDTO", description = "Get list of PersonneDTO with a given nom and prenom", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get list of PersonneDTO with a given nom and prenom", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = " Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personne/search/{nom}/{prenom}")
    ResponseEntity<List<PersonneDTO>> findPersonneByNomPrenom(
         @PathVariable(name = "nom") @Parameter(in = ParameterIn.PATH, required = false)    String nom,
         @PathVariable(name = "nom") @Parameter(in = ParameterIn.PATH, required = false)  String prenom);

    @Operation(summary = "Get list of PersonneDTO", description = "Get list of PersonneDTO with a given birthday", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get list of PersonneDTO with a given birthday", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = " Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personne/date_naissance/{dateNaissance}")
    ResponseEntity<List<PersonneDTO>> findPersonneByDateNaissance(@PathVariable  String dateNaissance);

    @Operation(summary = "Get list of PersonneDTO", description = "Get list of PersonneDTO with a given lastname", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get list of PersonneDTO with a given lastname", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = " Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personne/name_search/{nom}")
    ResponseEntity<List<PersonneDTO>> findPersonneByNom(@PathVariable  String nom);

    @Operation(summary = "Get list of PersonneDTO", description = "Get list of PersonneDTO with a given lastname", tags = "PersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get list of PersonneDTO with a given lastname", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = " Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/personne/firstname_search/{prenom}")
    ResponseEntity<List<PersonneDTO>> findPersonneByPrenom(@PathVariable  String prenom);
    // end user code
}
