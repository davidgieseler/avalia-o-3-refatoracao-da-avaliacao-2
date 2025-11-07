package br.com.aordemdos4.mapper;

import br.com.aordemdos4.dto.GameMasterRequestDTO;
import br.com.aordemdos4.dto.GameMasterResponseDTO;
import br.com.aordemdos4.model.GameMaster;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GameMasterMapper {
    GameMaster toEntity(GameMasterRequestDTO dto);
    GameMasterResponseDTO toResponseDTO(GameMaster entity);
}