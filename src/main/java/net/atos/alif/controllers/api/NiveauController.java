package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.NiveauDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface NiveauController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create NiveauDTO", description = "Create a new NiveauDTO", tags = "NiveauDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created NiveauDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/niveau")
    ResponseEntity<NiveauDTO> createNiveau(@RequestBody NiveauDTO niveauDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update NiveauDTO", description = "Update a NiveauDTO with new values", tags = "NiveauDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a NiveauDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/niveau")
    ResponseEntity<NiveauDTO> updateNiveau(@RequestBody NiveauDTO niveauDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all NiveauDTOs", description = "Get a list of NiveauDTOs", tags = "NiveauDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of NiveauDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "NiveauDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/niveau")
    ResponseEntity<List<NiveauDTO>> findAllNiveaus();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a NiveauDTO", description = "Get a NiveauDTO with a given id", tags = "NiveauDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a NiveauDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "NiveauDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/niveau/{id}")
    ResponseEntity<NiveauDTO> findNiveauById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a NiveauDTO", description = "Delete a NiveauDTO with a given id", tags = "NiveauDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a NiveauDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "NiveauDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/niveau/{id}")
    void deleteNiveau(@PathVariable Long id);
}
