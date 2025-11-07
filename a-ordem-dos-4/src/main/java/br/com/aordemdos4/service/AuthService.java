package br.com.aordemdos4.service;

import br.com.aordemdos4.dto.AuthRequestDTO;
import br.com.aordemdos4.dto.AuthResponseDTO;
import br.com.aordemdos4.model.GameMaster;
import br.com.aordemdos4.repository.GameMasterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final GameMasterRepository gameMasterRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponseDTO login(AuthRequestDTO request) {
        GameMaster gameMaster = gameMasterRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), gameMaster.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        String token = jwtService.generateToken(gameMaster);
        return new AuthResponseDTO(token);
    }
}