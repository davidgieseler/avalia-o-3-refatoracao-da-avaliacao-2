package br.com.aordemdos4.controller;

import br.com.aordemdos4.dto.GameMasterRequestDTO;
import br.com.aordemdos4.dto.GameMasterResponseDTO;
import br.com.aordemdos4.service.GameMasterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/game-masters") // Endpoint in English
@RequiredArgsConstructor
@Tag(name = "Game Masters", description = "Endpoints for managing Game Masters") // Swagger tag
public class GameMasterController {

    private final GameMasterService gameMasterService;

    @PostMapping
    @Operation(summary = "Creates a new Game Master", description = "Registers a new Game Master in the system")
    @ApiResponse(responseCode = "201", description = "Game Master created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    public ResponseEntity<GameMasterResponseDTO> createGameMaster(@Valid @RequestBody GameMasterRequestDTO requestDTO) {
        GameMasterResponseDTO response = gameMasterService.createGameMaster(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}