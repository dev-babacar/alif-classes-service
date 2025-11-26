package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ProgrammeDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ProgrammeController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ProgrammeDTO", description = "Create a new ProgrammeDTO", tags = "ProgrammeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ProgrammeDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ProgrammeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/programme")
    ResponseEntity<ProgrammeDTO> createProgramme(@RequestBody ProgrammeDTO programmeDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ProgrammeDTO", description = "Update a ProgrammeDTO with new values", tags = "ProgrammeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ProgrammeDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ProgrammeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/programme")
    ResponseEntity<ProgrammeDTO> updateProgramme(@RequestBody ProgrammeDTO programmeDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ProgrammeDTOs", description = "Get a list of ProgrammeDTOs", tags = "ProgrammeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ProgrammeDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ProgrammeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ProgrammeDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/programme")
    ResponseEntity<List<ProgrammeDTO>> findAllProgrammes();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ProgrammeDTO", description = "Get a ProgrammeDTO with a given id", tags = "ProgrammeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ProgrammeDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ProgrammeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ProgrammeDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/programme/{id}")
    ResponseEntity<ProgrammeDTO> findProgrammeById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ProgrammeDTO", description = "Delete a ProgrammeDTO with a given id", tags = "ProgrammeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ProgrammeDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ProgrammeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ProgrammeDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/programme/{id}")
    void deleteProgramme(@PathVariable Long id);
}
