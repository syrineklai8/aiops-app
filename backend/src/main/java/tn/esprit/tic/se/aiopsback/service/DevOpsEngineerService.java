package tn.esprit.tic.se.aiopsback.service;

import tn.esprit.tic.se.aiopsback.Interface.IDevOpsEngineerService;
import tn.esprit.tic.se.aiopsback.entity.DevOpsEngineerRequest;
import tn.esprit.tic.se.aiopsback.entity.Role;
import tn.esprit.tic.se.aiopsback.entity.User;
import tn.esprit.tic.se.aiopsback.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DevOpsEngineerService implements IDevOpsEngineerService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public User createEngineer(DevOpsEngineerRequest request) {

    if (userRepository.existsByUsername(request.getUsername())) {
      throw new RuntimeException("Username déjà utilisé");
    }

    User engineer = User.builder()
      .username(request.getUsername())
      .password(passwordEncoder.encode(request.getPassword()))
      .email(request.getEmail())
      .firstName(request.getFirstName())
      .lastName(request.getLastName())
      .experience(request.getExperience())
      .dateOfBirth(request.getDateOfBirth())
      .role(Role.DEVOPS_ENGINEER)
      .build();

    return userRepository.save(engineer);
  }

  @Override
  public List<User> getAllEngineers() {
    return userRepository.findAll()
      .stream()
      .filter(user -> user.getRole() == Role.DEVOPS_ENGINEER)
      .toList();
  }

  @Override
  public User getEngineerById(Long id) {
    return userRepository.findById(id)
      .filter(user -> user.getRole() == Role.DEVOPS_ENGINEER)
      .orElseThrow(() -> new RuntimeException("Engineer not found"));
  }

  @Override
  public void deleteEngineer(Long id) {
    User user = getEngineerById(id);
    userRepository.delete(user);
  }
}
