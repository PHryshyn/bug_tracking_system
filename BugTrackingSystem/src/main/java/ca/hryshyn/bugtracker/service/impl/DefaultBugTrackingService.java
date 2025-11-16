package ca.hryshyn.bugtracker.service.impl;

import ca.hryshyn.bugtracker.dao.BugRepository;
import ca.hryshyn.bugtracker.dao.SeverityRepository;
import ca.hryshyn.bugtracker.dao.entity.Bug;
import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import ca.hryshyn.bugtracker.model.Severity;
import ca.hryshyn.bugtracker.service.BugTrackingService;
import ca.hryshyn.bugtracker.util.EntityMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultBugTrackingService implements BugTrackingService {

  private final SeverityRepository severityRepository;
  private final BugRepository bugRepository;
  private final EntityMapper entityMapper;

  @Override
  public void submit(BugCreateDTO bug) {
    Bug entity = entityMapper.toCreateEntity(bug);
    bugRepository.save(entity);
  }

  @Override
  public List<BugDto> findAllBugDtos() {
    return bugRepository.findAll().stream()
        .map(entityMapper::toBugDto)
        .toList();
  }

  @Override
  public List<Severity> findSeverities() {
    return severityRepository.findAll().stream()
        .map(s -> Severity.fromId(s.getId()))
        .toList();
  }

}
