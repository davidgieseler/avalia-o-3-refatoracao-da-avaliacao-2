package br.com.aordemdos4.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CampaignRequestDTO {
    @NotBlank(message = "Campaign name cannot be blank")
    private String name;
}