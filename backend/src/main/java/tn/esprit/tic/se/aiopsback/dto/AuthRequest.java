package tn.esprit.tic.se.aiopsback.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRequest {
  private String username;
  private String password;
}
