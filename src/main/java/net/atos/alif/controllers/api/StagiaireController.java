package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.StagiaireDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface StagiaireController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create StagiaireDTO", description = "Create a new StagiaireDTO", tags = "StagiaireDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created StagiaireDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = StagiaireDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/stagiaire")
    ResponseEntity<StagiaireDTO> createStagiaire(@RequestBody StagiaireDTO stagiaireDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update StagiaireDTO", description = "Update a StagiaireDTO with new values", tags = "StagiaireDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a StagiaireDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = StagiaireDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/stagiaire")
    ResponseEntity<StagiaireDTO> updateStagiaire(@RequestBody StagiaireDTO stagiaireDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all StagiaireDTOs", description = "Get a list of StagiaireDTOs", tags = "StagiaireDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of StagiaireDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = StagiaireDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "StagiaireDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/stagiaire")
    ResponseEntity<List<StagiaireDTO>> findAllStagiaires();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a StagiaireDTO", description = "Get a StagiaireDTO with a given id", tags = "StagiaireDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a StagiaireDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = StagiaireDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "StagiaireDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/stagiaire/{id}")
    ResponseEntity<StagiaireDTO> findStagiaireById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a StagiaireDTO", description = "Delete a StagiaireDTO with a given id", tags = "StagiaireDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a StagiaireDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = StagiaireDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "StagiaireDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/stagiaire/{id}")
    void deleteStagiaire(@PathVariable Long id);
}
