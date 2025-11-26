package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.CompetenceDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface CompetenceController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create CompetenceDTO", description = "Create a new CompetenceDTO", tags = "CompetenceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created CompetenceDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetenceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/competence")
    ResponseEntity<CompetenceDTO> createCompetence(@RequestBody CompetenceDTO competenceDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update CompetenceDTO", description = "Update a CompetenceDTO with new values", tags = "CompetenceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a CompetenceDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetenceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/competence")
    ResponseEntity<CompetenceDTO> updateCompetence(@RequestBody CompetenceDTO competenceDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all CompetenceDTOs", description = "Get a list of CompetenceDTOs", tags = "CompetenceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of CompetenceDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetenceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompetenceDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/competence")
    ResponseEntity<List<CompetenceDTO>> findAllCompetences();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a CompetenceDTO", description = "Get a CompetenceDTO with a given id", tags = "CompetenceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a CompetenceDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetenceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompetenceDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/competence/{id}")
    ResponseEntity<CompetenceDTO> findCompetenceById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a CompetenceDTO", description = "Delete a CompetenceDTO with a given id", tags = "CompetenceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a CompetenceDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetenceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompetenceDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/competence/{id}")
    void deleteCompetence(@PathVariable Long id);
}
