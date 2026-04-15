package tn.esprit.tic.se.aiopsback.controller;

import tn.esprit.tic.se.aiopsback.dto.AuthRequest;
import tn.esprit.tic.se.aiopsback.dto.AuthResponse;
import tn.esprit.tic.se.aiopsback.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @PostMapping("/register")
  public AuthResponse register(@RequestBody AuthRequest request,
                               @RequestParam(defaultValue = "USER") String role) {
    return authService.register(request, role);
  }

  @PostMapping("/login")
  public AuthResponse login(@RequestBody AuthRequest request) {
    return authService.login(request);
  }
}
