package ca.hryshyn.bugtracker.service;

import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import ca.hryshyn.bugtracker.model.Severity;
import java.util.List;

public interface BugTrackingService {

  void submit(BugCreateDTO bug);

  List<BugDto> findAllBugDtos();

  List<Severity> findSeverities();

}
