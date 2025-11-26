package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.CompetencePersonneDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface CompetencePersonneController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create CompetencePersonneDTO", description = "Create a new CompetencePersonneDTO", tags = "CompetencePersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created CompetencePersonneDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetencePersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/competencePersonne")
    ResponseEntity<CompetencePersonneDTO> createCompetencePersonne(@RequestBody CompetencePersonneDTO competencePersonneDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update CompetencePersonneDTO", description = "Update a CompetencePersonneDTO with new values", tags = "CompetencePersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a CompetencePersonneDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetencePersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/competencePersonne")
    ResponseEntity<CompetencePersonneDTO> updateCompetencePersonne(@RequestBody CompetencePersonneDTO competencePersonneDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all CompetencePersonneDTOs", description = "Get a list of CompetencePersonneDTOs", tags = "CompetencePersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of CompetencePersonneDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetencePersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompetencePersonneDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/competencePersonne")
    ResponseEntity<List<CompetencePersonneDTO>> findAllCompetencePersonnes();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a CompetencePersonneDTO", description = "Get a CompetencePersonneDTO with a given id", tags = "CompetencePersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a CompetencePersonneDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetencePersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompetencePersonneDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/competencePersonne/{id}")
    ResponseEntity<CompetencePersonneDTO> findCompetencePersonneById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a CompetencePersonneDTO", description = "Delete a CompetencePersonneDTO with a given id", tags = "CompetencePersonneDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a CompetencePersonneDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompetencePersonneDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompetencePersonneDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/competencePersonne/{id}")
    void deleteCompetencePersonne(@PathVariable Long id);
}
