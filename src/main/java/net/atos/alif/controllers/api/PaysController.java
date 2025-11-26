package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.PaysDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface PaysController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create PaysDTO", description = "Create a new PaysDTO", tags = "PaysDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created PaysDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PaysDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/pays")
    ResponseEntity<PaysDTO> createPays(@RequestBody PaysDTO paysDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update PaysDTO", description = "Update a PaysDTO with new values", tags = "PaysDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a PaysDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PaysDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/pays")
    ResponseEntity<PaysDTO> updatePays(@RequestBody PaysDTO paysDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all PaysDTOs", description = "Get a list of PaysDTOs", tags = "PaysDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of PaysDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PaysDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PaysDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/pays")
    ResponseEntity<List<PaysDTO>> findAllPayss();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a PaysDTO", description = "Get a PaysDTO with a given id", tags = "PaysDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a PaysDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PaysDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PaysDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/pays/{id}")
    ResponseEntity<PaysDTO> findPaysById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a PaysDTO", description = "Delete a PaysDTO with a given id", tags = "PaysDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a PaysDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = PaysDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "PaysDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/pays/{id}")
    void deletePays(@PathVariable Long id);
}
