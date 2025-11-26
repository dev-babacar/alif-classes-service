package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ClasseDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ClasseController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ClasseDTO", description = "Create a new ClasseDTO", tags = "ClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ClasseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/classe")
    ResponseEntity<ClasseDTO> createClasse(@RequestBody ClasseDTO classeDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ClasseDTO", description = "Update a ClasseDTO with new values", tags = "ClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ClasseDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/classe")
    ResponseEntity<ClasseDTO> updateClasse(@RequestBody ClasseDTO classeDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ClasseDTOs", description = "Get a list of ClasseDTOs", tags = "ClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ClasseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClasseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/classe")
    ResponseEntity<List<ClasseDTO>> findAllClasses();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ClasseDTO", description = "Get a ClasseDTO with a given id", tags = "ClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ClasseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClasseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/classe/{id}")
    ResponseEntity<ClasseDTO> findClasseById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ClasseDTO", description = "Delete a ClasseDTO with a given id", tags = "ClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ClasseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClasseDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/classe/{id}")
    void deleteClasse(@PathVariable Long id);
}
