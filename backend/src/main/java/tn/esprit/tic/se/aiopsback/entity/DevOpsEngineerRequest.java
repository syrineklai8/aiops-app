package tn.esprit.tic.se.aiopsback.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DevOpsEngineerRequest {
  private String username;
  private String password;
  private String email;
  private String firstName;
  private String lastName;
  private Integer experience;
  private String dateOfBirth;
}
