package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.MensualiteDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface MensualiteController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create MensualiteDTO", description = "Create a new MensualiteDTO", tags = "MensualiteDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created MensualiteDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = MensualiteDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/mensualite")
    ResponseEntity<MensualiteDTO> createMensualite(@RequestBody MensualiteDTO mensualiteDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update MensualiteDTO", description = "Update a MensualiteDTO with new values", tags = "MensualiteDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a MensualiteDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = MensualiteDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/mensualite")
    ResponseEntity<MensualiteDTO> updateMensualite(@RequestBody MensualiteDTO mensualiteDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all MensualiteDTOs", description = "Get a list of MensualiteDTOs", tags = "MensualiteDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of MensualiteDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = MensualiteDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "MensualiteDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/mensualite")
    ResponseEntity<List<MensualiteDTO>> findAllMensualites();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a MensualiteDTO", description = "Get a MensualiteDTO with a given id", tags = "MensualiteDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a MensualiteDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = MensualiteDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "MensualiteDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/mensualite/{id}")
    ResponseEntity<MensualiteDTO> findMensualiteById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a MensualiteDTO", description = "Delete a MensualiteDTO with a given id", tags = "MensualiteDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a MensualiteDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = MensualiteDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "MensualiteDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/mensualite/{id}")
    void deleteMensualite(@PathVariable Long id);
}
