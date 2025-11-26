package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.CompteUtilisateurDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface CompteUtilisateurController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create CompteUtilisateurDTO", description = "Create a new CompteUtilisateurDTO", tags = "CompteUtilisateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created CompteUtilisateurDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompteUtilisateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/compteUtilisateur")
    ResponseEntity<CompteUtilisateurDTO> createCompteUtilisateur(@RequestBody CompteUtilisateurDTO compteUtilisateurDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update CompteUtilisateurDTO", description = "Update a CompteUtilisateurDTO with new values", tags = "CompteUtilisateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a CompteUtilisateurDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompteUtilisateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/compteUtilisateur")
    ResponseEntity<CompteUtilisateurDTO> updateCompteUtilisateur(@RequestBody CompteUtilisateurDTO compteUtilisateurDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all CompteUtilisateurDTOs", description = "Get a list of CompteUtilisateurDTOs", tags = "CompteUtilisateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of CompteUtilisateurDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompteUtilisateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompteUtilisateurDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/compteUtilisateur")
    ResponseEntity<List<CompteUtilisateurDTO>> findAllCompteUtilisateurs();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a CompteUtilisateurDTO", description = "Get a CompteUtilisateurDTO with a given id", tags = "CompteUtilisateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a CompteUtilisateurDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompteUtilisateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompteUtilisateurDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/compteUtilisateur/{id}")
    ResponseEntity<CompteUtilisateurDTO> findCompteUtilisateurById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a CompteUtilisateurDTO", description = "Delete a CompteUtilisateurDTO with a given id", tags = "CompteUtilisateurDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a CompteUtilisateurDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CompteUtilisateurDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CompteUtilisateurDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/compteUtilisateur/{id}")
    void deleteCompteUtilisateur(@PathVariable Long id);
}
