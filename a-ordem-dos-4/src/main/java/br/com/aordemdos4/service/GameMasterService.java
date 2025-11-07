package br.com.aordemdos4.service;

import br.com.aordemdos4.dto.GameMasterRequestDTO;
import br.com.aordemdos4.dto.GameMasterResponseDTO;

public interface GameMasterService {
    GameMasterResponseDTO createGameMaster(GameMasterRequestDTO requestDTO);
}