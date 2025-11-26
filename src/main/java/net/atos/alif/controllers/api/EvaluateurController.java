package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.EvaluateurDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface EvaluateurController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create EvaluateurDTO", description = "Create a new EvaluateurDTO", tags = "EvaluateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created EvaluateurDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = EvaluateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/evaluateur")
    ResponseEntity<EvaluateurDTO> createEvaluateur(@RequestBody EvaluateurDTO evaluateurDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update EvaluateurDTO", description = "Update a EvaluateurDTO with new values", tags = "EvaluateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a EvaluateurDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = EvaluateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/evaluateur")
    ResponseEntity<EvaluateurDTO> updateEvaluateur(@RequestBody EvaluateurDTO evaluateurDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all EvaluateurDTOs", description = "Get a list of EvaluateurDTOs", tags = "EvaluateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of EvaluateurDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = EvaluateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "EvaluateurDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/evaluateur")
    ResponseEntity<List<EvaluateurDTO>> findAllEvaluateurs();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a EvaluateurDTO", description = "Get a EvaluateurDTO with a given id", tags = "EvaluateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a EvaluateurDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = EvaluateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "EvaluateurDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/evaluateur/{id}")
    ResponseEntity<EvaluateurDTO> findEvaluateurById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a EvaluateurDTO", description = "Delete a EvaluateurDTO with a given id", tags = "EvaluateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a EvaluateurDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = EvaluateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "EvaluateurDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/evaluateur/{id}")
    void deleteEvaluateur(@PathVariable Long id);
}
