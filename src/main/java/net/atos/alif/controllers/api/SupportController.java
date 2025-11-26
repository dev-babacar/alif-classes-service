package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.SupportDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface SupportController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create SupportDTO", description = "Create a new SupportDTO", tags = "SupportDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created SupportDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SupportDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/support")
    ResponseEntity<SupportDTO> createSupport(@RequestBody SupportDTO supportDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update SupportDTO", description = "Update a SupportDTO with new values", tags = "SupportDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a SupportDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SupportDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/support")
    ResponseEntity<SupportDTO> updateSupport(@RequestBody SupportDTO supportDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all SupportDTOs", description = "Get a list of SupportDTOs", tags = "SupportDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of SupportDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SupportDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SupportDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/support")
    ResponseEntity<List<SupportDTO>> findAllSupports();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a SupportDTO", description = "Get a SupportDTO with a given id", tags = "SupportDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a SupportDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SupportDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SupportDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/support/{id}")
    ResponseEntity<SupportDTO> findSupportById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a SupportDTO", description = "Delete a SupportDTO with a given id", tags = "SupportDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a SupportDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SupportDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SupportDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/support/{id}")
    void deleteSupport(@PathVariable Long id);
}
