package tn.esprit.tic.se.aiopsback.Interface;

import tn.esprit.tic.se.aiopsback.entity.DevOpsEngineerRequest;
import tn.esprit.tic.se.aiopsback.entity.User;

import java.util.List;

public interface IDevOpsEngineerService {

  User createEngineer(DevOpsEngineerRequest request);

  List<User> getAllEngineers();

  User getEngineerById(Long id);

  void deleteEngineer(Long id);
}
