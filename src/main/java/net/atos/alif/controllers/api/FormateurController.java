package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.FormateurDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface FormateurController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create FormateurDTO", description = "Create a new FormateurDTO", tags = "FormateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created FormateurDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = FormateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/formateur")
    ResponseEntity<FormateurDTO> createFormateur(@RequestBody FormateurDTO formateurDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update FormateurDTO", description = "Update a FormateurDTO with new values", tags = "FormateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a FormateurDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = FormateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/formateur")
    ResponseEntity<FormateurDTO> updateFormateur(@RequestBody FormateurDTO formateurDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all FormateurDTOs", description = "Get a list of FormateurDTOs", tags = "FormateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of FormateurDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = FormateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FormateurDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/formateur")
    ResponseEntity<List<FormateurDTO>> findAllFormateurs();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a FormateurDTO", description = "Get a FormateurDTO with a given id", tags = "FormateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a FormateurDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = FormateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FormateurDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/formateur/{id}")
    ResponseEntity<FormateurDTO> findFormateurById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a FormateurDTO", description = "Delete a FormateurDTO with a given id", tags = "FormateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a FormateurDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = FormateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FormateurDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/formateur/{id}")
    void deleteFormateur(@PathVariable Long id);
}
