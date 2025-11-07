package br.com.aordemdos4.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CampaignStatus {

    ACTIVE("Ativa", "A campanha está aceitando novos jogadores."),
    PAUSED("Pausada", "A campanha está temporariamente suspensa."),
    ARCHIVED("Arquivada", "A campanha foi finalizada e está arquivada.");

    private final String displayName;
    private final String description;
}