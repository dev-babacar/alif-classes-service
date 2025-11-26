package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ObjectifDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ObjectifController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ObjectifDTO", description = "Create a new ObjectifDTO", tags = "ObjectifDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ObjectifDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ObjectifDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/objectif")
    ResponseEntity<ObjectifDTO> createObjectif(@RequestBody ObjectifDTO objectifDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ObjectifDTO", description = "Update a ObjectifDTO with new values", tags = "ObjectifDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ObjectifDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ObjectifDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/objectif")
    ResponseEntity<ObjectifDTO> updateObjectif(@RequestBody ObjectifDTO objectifDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ObjectifDTOs", description = "Get a list of ObjectifDTOs", tags = "ObjectifDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ObjectifDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ObjectifDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ObjectifDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/objectif")
    ResponseEntity<List<ObjectifDTO>> findAllObjectifs();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ObjectifDTO", description = "Get a ObjectifDTO with a given id", tags = "ObjectifDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ObjectifDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ObjectifDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ObjectifDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/objectif/{id}")
    ResponseEntity<ObjectifDTO> findObjectifById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ObjectifDTO", description = "Delete a ObjectifDTO with a given id", tags = "ObjectifDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ObjectifDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ObjectifDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ObjectifDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/objectif/{id}")
    void deleteObjectif(@PathVariable Long id);
}
