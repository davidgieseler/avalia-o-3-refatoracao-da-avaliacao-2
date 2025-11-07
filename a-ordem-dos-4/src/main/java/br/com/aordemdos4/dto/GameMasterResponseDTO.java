package br.com.aordemdos4.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GameMasterResponseDTO {
    private String id;
    private String name;
    private String email;
    private LocalDateTime createdAt;
}