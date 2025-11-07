package br.com.aordemdos4.controller;

import br.com.aordemdos4.dto.CampaignRequestDTO;
import br.com.aordemdos4.dto.CampaignResponseDTO;
import br.com.aordemdos4.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
@RequiredArgsConstructor
@Tag(name = "Campaigns", description = "Endpoints for managing Campaigns")
@SecurityRequirement(name = "bearerAuth")
public class CampaignController {

    private final CampaignService campaignService;

    @PostMapping
    @Operation(summary = "Creates a new Campaign", description = "Creates a new campaign for the authenticated Game Master")
    @ApiResponse(responseCode = "201", description = "Campaign created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    @ApiResponse(responseCode = "403", description = "Forbidden - JWT Token is required")
    public ResponseEntity<CampaignResponseDTO> createCampaign(@Valid @RequestBody CampaignRequestDTO requestDTO) {
        CampaignResponseDTO response = campaignService.createCampaign(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Lists Campaigns", description = "Lists all campaigns created by the authenticated Game Master")
    @ApiResponse(responseCode = "200", description = "Campaigns listed successfully")
    @ApiResponse(responseCode = "403", description = "Forbidden - JWT Token is required")
    public ResponseEntity<List<CampaignResponseDTO>> getMyCampaigns() {
        List<CampaignResponseDTO> response = campaignService.getCampaignsByAuthenticatedGameMaster();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Gets a specific Campaign by ID", description = "Gets the details of a specific campaign if it belongs to the authenticated Game Master")
    @ApiResponse(responseCode = "200", description = "Campaign details returned successfully")
    @ApiResponse(responseCode = "403", description = "Forbidden - User does not own this campaign or JWT Token is missing")
    @ApiResponse(responseCode = "404", description = "Campaign not found with the given ID")
    public ResponseEntity<CampaignResponseDTO> getCampaignById(@PathVariable String id) {
        CampaignResponseDTO response = campaignService.getCampaignById(id);
        return ResponseEntity.ok(response);
    }
}