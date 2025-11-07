package br.com.aordemdos4.model;

import br.com.aordemdos4.model.enums.CampaignStatus;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "campaigns")
public class Campaign {
    @Id
    private String id;
    private String gameMasterId;
    private String name;
    @Indexed(unique = true)
    private String code;
    private CampaignStatus status;
    @CreatedDate
    private LocalDateTime createdAt;
}