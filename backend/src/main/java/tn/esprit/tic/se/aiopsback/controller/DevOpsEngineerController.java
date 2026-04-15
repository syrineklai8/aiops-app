package tn.esprit.tic.se.aiopsback.controller;

import tn.esprit.tic.se.aiopsback.Interface.IDevOpsEngineerService;
import tn.esprit.tic.se.aiopsback.entity.DevOpsEngineerRequest;
import tn.esprit.tic.se.aiopsback.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/engineers")
@RequiredArgsConstructor
public class DevOpsEngineerController {

  private final IDevOpsEngineerService engineerService;

  @PostMapping
  public User createEngineer(@RequestBody DevOpsEngineerRequest request) {
    return engineerService.createEngineer(request);
  }

  @GetMapping
  public List<User> getAllEngineers() {
    return engineerService.getAllEngineers();
  }

  @GetMapping("/{id}")
  public User getEngineer(@PathVariable Long id) {
    return engineerService.getEngineerById(id);
  }

  @DeleteMapping("/{id}")
  public void deleteEngineer(@PathVariable Long id) {
    engineerService.deleteEngineer(id);
  }
}
