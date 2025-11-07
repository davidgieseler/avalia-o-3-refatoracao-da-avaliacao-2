package br.com.aordemdos4.service;

import br.com.aordemdos4.dto.GameMasterRequestDTO;
import br.com.aordemdos4.dto.GameMasterResponseDTO;
import br.com.aordemdos4.mapper.GameMasterMapper;
import br.com.aordemdos4.model.GameMaster;
import br.com.aordemdos4.repository.GameMasterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameMasterServiceImpl implements GameMasterService {

    private final GameMasterRepository gameMasterRepository;
    private final GameMasterMapper gameMasterMapper;
    private final PasswordEncoder passwordEncoder; // INJETAR O PASSWORD ENCODER

    @Override
    public GameMasterResponseDTO createGameMaster(GameMasterRequestDTO requestDTO) {
        // 1. Validate if email already exists
        gameMasterRepository.findByEmail(requestDTO.getEmail()).ifPresent(gm -> {
            throw new IllegalArgumentException("Email already registered."); // We will create a custom exception later
        });

        // 2. Convert DTO to Entity
        GameMaster gameMaster = gameMasterMapper.toEntity(requestDTO);

        // TODO: Encrypt the password before saving
         gameMaster.setPassword(passwordEncoder.encode(requestDTO.getPassword()));

        // 3. Save to the database
        GameMaster savedGameMaster = gameMasterRepository.save(gameMaster);

        // 4. Convert saved Entity to a Response DTO and return
        return gameMasterMapper.toResponseDTO(savedGameMaster);
    }
}