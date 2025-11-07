package br.com.aordemdos4.service;

import br.com.aordemdos4.dto.CampaignRequestDTO;
import br.com.aordemdos4.dto.CampaignResponseDTO;

import java.util.List;

public interface CampaignService {
    CampaignResponseDTO createCampaign(CampaignRequestDTO requestDTO);
    List<CampaignResponseDTO> getCampaignsByAuthenticatedGameMaster();
    CampaignResponseDTO getCampaignById(String id);
}