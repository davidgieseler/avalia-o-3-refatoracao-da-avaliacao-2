package br.com.aordemdos4.service;

import br.com.aordemdos4.dto.CampaignRequestDTO;
import br.com.aordemdos4.dto.CampaignResponseDTO;
import br.com.aordemdos4.exception.CampaignNotFoundException;
import br.com.aordemdos4.exception.ForbiddenAccessException;
import br.com.aordemdos4.mapper.CampaignMapper;
import br.com.aordemdos4.model.Campaign;
import br.com.aordemdos4.model.enums.CampaignStatus;
import br.com.aordemdos4.model.GameMaster;
import br.com.aordemdos4.repository.CampaignRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CampaignServiceImpl implements CampaignService {

    private final CampaignRepository campaignRepository;
    private final CampaignMapper campaignMapper; // Injetar o mapper
    private static final String CHARS = "ABCDEFGHIJKLMNPQRSTUVWXYZ123456789";
    private static final int CODE_LENGTH = 6;
    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    public CampaignResponseDTO createCampaign(CampaignRequestDTO requestDTO) {
        // 1. Pega o Game Master autenticado
        GameMaster authenticatedUser = (GameMaster) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. Converte o DTO de requisição para a entidade Campaign
        Campaign campaign = campaignMapper.toEntity(requestDTO);

        // 3. Popula os campos restantes
        campaign.setGameMasterId(authenticatedUser.getId());
        campaign.setStatus(CampaignStatus.ACTIVE);
        campaign.setCode(generateUniqueCode());

        // 4. Salva a entidade no banco
        Campaign savedCampaign = campaignRepository.save(campaign);

        // 5. Converte a entidade salva para um DTO de resposta e retorna
        return campaignMapper.toResponseDTO(savedCampaign);
    }

    private String generateUniqueCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder(CODE_LENGTH);
            for (int i = 0; i < CODE_LENGTH; i++) {
                sb.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
            }
            code = sb.toString();
        } while (campaignRepository.findByCode(code).isPresent());
        return code;
    }

    @Override
    public List<CampaignResponseDTO> getCampaignsByAuthenticatedGameMaster() {
        // 1. Pega o Game Master autenticado
        GameMaster authenticatedUser = (GameMaster) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. Busca todas as campanhas pelo ID do Game Master
        List<Campaign> campaigns = campaignRepository.findByGameMasterId(authenticatedUser.getId());

        // 3. Mapeia a lista de entidades para uma lista de DTOs e retorna
        return campaigns.stream()
                .map(campaignMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CampaignResponseDTO getCampaignById(String id) {
        // 1. Pega o Game Master autenticado
        GameMaster authenticatedUser = (GameMaster) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. Busca a campanha pelo ID no banco de dados
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new CampaignNotFoundException("Campanha com ID " + id + " não encontrada."));

        // 3. VERIFICAÇÃO DE SEGURANÇA: Checa se o mestre logado é o dono da campanha
        if (!campaign.getGameMasterId().equals(authenticatedUser.getId())) {
            throw new ForbiddenAccessException("Você não tem permissão para acessar esta campanha.");
        }

        // 4. Mapeia a entidade para DTO e retorna
        return campaignMapper.toResponseDTO(campaign);
    }
}