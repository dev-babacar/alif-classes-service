package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.NiveauTypeTestDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface NiveauTypeTestController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create NiveauTypeTestDTO", description = "Create a new NiveauTypeTestDTO", tags = "NiveauTypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created NiveauTypeTestDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauTypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/niveauTypeTest")
    ResponseEntity<NiveauTypeTestDTO> createNiveauTypeTest(@RequestBody NiveauTypeTestDTO niveauTypeTestDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update NiveauTypeTestDTO", description = "Update a NiveauTypeTestDTO with new values", tags = "NiveauTypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a NiveauTypeTestDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauTypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/niveauTypeTest")
    ResponseEntity<NiveauTypeTestDTO> updateNiveauTypeTest(@RequestBody NiveauTypeTestDTO niveauTypeTestDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all NiveauTypeTestDTOs", description = "Get a list of NiveauTypeTestDTOs", tags = "NiveauTypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of NiveauTypeTestDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauTypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "NiveauTypeTestDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/niveauTypeTest")
    ResponseEntity<List<NiveauTypeTestDTO>> findAllNiveauTypeTests();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a NiveauTypeTestDTO", description = "Get a NiveauTypeTestDTO with a given id", tags = "NiveauTypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a NiveauTypeTestDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauTypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "NiveauTypeTestDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/niveauTypeTest/{id}")
    ResponseEntity<NiveauTypeTestDTO> findNiveauTypeTestById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a NiveauTypeTestDTO", description = "Delete a NiveauTypeTestDTO with a given id", tags = "NiveauTypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a NiveauTypeTestDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = NiveauTypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "NiveauTypeTestDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/niveauTypeTest/{id}")
    void deleteNiveauTypeTest(@PathVariable Long id);
}
