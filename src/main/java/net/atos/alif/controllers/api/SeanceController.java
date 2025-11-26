package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.SeanceDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface SeanceController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create SeanceDTO", description = "Create a new SeanceDTO", tags = "SeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created SeanceDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/seance")
    ResponseEntity<SeanceDTO> createSeance(@RequestBody SeanceDTO seanceDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update SeanceDTO", description = "Update a SeanceDTO with new values", tags = "SeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a SeanceDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/seance")
    ResponseEntity<SeanceDTO> updateSeance(@RequestBody SeanceDTO seanceDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all SeanceDTOs", description = "Get a list of SeanceDTOs", tags = "SeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of SeanceDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SeanceDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/seance")
    ResponseEntity<List<SeanceDTO>> findAllSeances();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a SeanceDTO", description = "Get a SeanceDTO with a given id", tags = "SeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a SeanceDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SeanceDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/seance/{id}")
    ResponseEntity<SeanceDTO> findSeanceById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a SeanceDTO", description = "Delete a SeanceDTO with a given id", tags = "SeanceDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a SeanceDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SeanceDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/seance/{id}")
    void deleteSeance(@PathVariable Long id);
}
