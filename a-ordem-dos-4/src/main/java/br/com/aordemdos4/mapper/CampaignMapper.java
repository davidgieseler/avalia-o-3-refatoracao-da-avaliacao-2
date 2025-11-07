package br.com.aordemdos4.mapper;

import br.com.aordemdos4.dto.CampaignRequestDTO;
import br.com.aordemdos4.dto.CampaignResponseDTO;
import br.com.aordemdos4.model.Campaign;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CampaignMapper {
    Campaign toEntity(CampaignRequestDTO dto);
    CampaignResponseDTO toResponseDTO(Campaign entity);
}