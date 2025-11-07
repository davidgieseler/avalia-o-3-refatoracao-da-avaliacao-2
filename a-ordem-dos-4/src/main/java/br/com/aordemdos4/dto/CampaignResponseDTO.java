package br.com.aordemdos4.dto;

import br.com.aordemdos4.model.enums.CampaignStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CampaignResponseDTO {
    private String id;
    private String name;
    private String code; // O código gerado para os jogadores entrarem
    private CampaignStatus status;
    private LocalDateTime createdAt;
}