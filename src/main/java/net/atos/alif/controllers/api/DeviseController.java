package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.DeviseDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface DeviseController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create DeviseDTO", description = "Create a new DeviseDTO", tags = "DeviseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created DeviseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = DeviseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/devise")
    ResponseEntity<DeviseDTO> createDevise(@RequestBody DeviseDTO deviseDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update DeviseDTO", description = "Update a DeviseDTO with new values", tags = "DeviseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a DeviseDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = DeviseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/devise")
    ResponseEntity<DeviseDTO> updateDevise(@RequestBody DeviseDTO deviseDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all DeviseDTOs", description = "Get a list of DeviseDTOs", tags = "DeviseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of DeviseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = DeviseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "DeviseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/devise")
    ResponseEntity<List<DeviseDTO>> findAllDevises();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a DeviseDTO", description = "Get a DeviseDTO with a given id", tags = "DeviseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a DeviseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = DeviseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "DeviseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/devise/{id}")
    ResponseEntity<DeviseDTO> findDeviseById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a DeviseDTO", description = "Delete a DeviseDTO with a given id", tags = "DeviseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a DeviseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = DeviseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "DeviseDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/devise/{id}")
    void deleteDevise(@PathVariable Long id);
}
