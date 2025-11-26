package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.HistoriqueSeanceDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface HistoriqueSeanceController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create HistoriqueSeanceDTO", description = "Create a new HistoriqueSeanceDTO", tags = "HistoriqueSeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created HistoriqueSeanceDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = HistoriqueSeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/historiqueSeance")
    ResponseEntity<HistoriqueSeanceDTO> createHistoriqueSeance(@RequestBody HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update HistoriqueSeanceDTO", description = "Update a HistoriqueSeanceDTO with new values", tags = "HistoriqueSeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a HistoriqueSeanceDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = HistoriqueSeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/historiqueSeance")
    ResponseEntity<HistoriqueSeanceDTO> updateHistoriqueSeance(@RequestBody HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all HistoriqueSeanceDTOs", description = "Get a list of HistoriqueSeanceDTOs", tags = "HistoriqueSeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of HistoriqueSeanceDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = HistoriqueSeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "HistoriqueSeanceDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/historiqueSeance")
    ResponseEntity<List<HistoriqueSeanceDTO>> findAllHistoriqueSeances();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a HistoriqueSeanceDTO", description = "Get a HistoriqueSeanceDTO with a given id", tags = "HistoriqueSeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a HistoriqueSeanceDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = HistoriqueSeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "HistoriqueSeanceDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/historiqueSeance/{id}")
    ResponseEntity<HistoriqueSeanceDTO> findHistoriqueSeanceById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a HistoriqueSeanceDTO", description = "Delete a HistoriqueSeanceDTO with a given id", tags = "HistoriqueSeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a HistoriqueSeanceDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = HistoriqueSeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "HistoriqueSeanceDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/historiqueSeance/{id}")
    void deleteHistoriqueSeance(@PathVariable Long id);
}
