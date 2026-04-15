package tn.esprit.tic.se.aiopsback.service;

import tn.esprit.tic.se.aiopsback.dto.AuthRequest;
import tn.esprit.tic.se.aiopsback.dto.AuthResponse;
import tn.esprit.tic.se.aiopsback.entity.Role;
import tn.esprit.tic.se.aiopsback.entity.User;
import tn.esprit.tic.se.aiopsback.repository.UserRepository;
import tn.esprit.tic.se.aiopsback.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  public AuthResponse register(AuthRequest request, String role) {
    if (userRepository.existsByUsername(request.getUsername())) {
      throw new RuntimeException("Ce username existe déjà");
    }

    Role userRole = Role.DEVOPS_ENGINEER;

    User user = User.builder()
      .username(request.getUsername())
      .password(passwordEncoder.encode(request.getPassword()))
      .role(userRole)
      .build();

    userRepository.save(user);

    String token = jwtService.generateToken(user.getUsername(), user.getRole().name());

    return AuthResponse.builder()
      .token(token)
      .username(user.getUsername())
      .role(user.getRole().name())
      .build();
  }

  public AuthResponse login(AuthRequest request) {
    authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(
        request.getUsername(),
        request.getPassword()
      )
    );

    User user = userRepository.findByUsername(request.getUsername())
      .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    String token = jwtService.generateToken(user.getUsername(), user.getRole().name());

    return AuthResponse.builder()
      .token(token)
      .username(user.getUsername())
      .role(user.getRole().name())
      .build();
  }
}
