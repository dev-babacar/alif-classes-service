package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.TypeTestDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface TypeTestController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create TypeTestDTO", description = "Create a new TypeTestDTO", tags = "TypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created TypeTestDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = TypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/typeTest")
    ResponseEntity<TypeTestDTO> createTypeTest(@RequestBody TypeTestDTO typeTestDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update TypeTestDTO", description = "Update a TypeTestDTO with new values", tags = "TypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a TypeTestDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = TypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/typeTest")
    ResponseEntity<TypeTestDTO> updateTypeTest(@RequestBody TypeTestDTO typeTestDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all TypeTestDTOs", description = "Get a list of TypeTestDTOs", tags = "TypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of TypeTestDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = TypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "TypeTestDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/typeTest")
    ResponseEntity<List<TypeTestDTO>> findAllTypeTests();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a TypeTestDTO", description = "Get a TypeTestDTO with a given id", tags = "TypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a TypeTestDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = TypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "TypeTestDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/typeTest/{id}")
    ResponseEntity<TypeTestDTO> findTypeTestById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a TypeTestDTO", description = "Delete a TypeTestDTO with a given id", tags = "TypeTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a TypeTestDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = TypeTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "TypeTestDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/typeTest/{id}")
    void deleteTypeTest(@PathVariable Long id);
}
