package ca.hryshyn.bugtracker.util.impl;

import static ca.hryshyn.bugtracker.model.Status.NEW;

import ca.hryshyn.bugtracker.dao.entity.Bug;
import ca.hryshyn.bugtracker.dao.entity.BugSeverity;
import ca.hryshyn.bugtracker.dao.entity.BugStatus;
import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import ca.hryshyn.bugtracker.model.Severity;
import ca.hryshyn.bugtracker.model.Status;
import ca.hryshyn.bugtracker.util.EntityMapper;
import org.springframework.stereotype.Component;

@Component
public class DefaultEntityMapper implements EntityMapper {

  @Override
  public Bug toCreateEntity(BugCreateDTO bugCreateDTO) {
    Bug bug = new Bug();
    bug.setTitle(bugCreateDTO.getTitle());
    bug.setDescription(bugCreateDTO.getDescription());
    bug.setBugSeverity(toSeverityEntity(bugCreateDTO.getSeverity()));
    bug.setBugStatus(toStatusEntity(NEW));
    return bug;
  }

  @Override
  public BugDto toBugDto(Bug bug) {
    BugDto bugDto = new BugDto();
    bugDto.setId(bug.getId());
    bugDto.setTitle(bug.getTitle());
    bugDto.setDescription(bug.getDescription());
    bugDto.setSeverity(bug.getBugSeverity().getName());
    bugDto.setStatus(bug.getBugStatus().getName());
    bugDto.setCreatedAt(bug.getCreatedAt());
    bugDto.setUpdatedAt(bug.getUpdatedAt());
    return bugDto;
  }

  private BugSeverity toSeverityEntity(Severity severity) {
    BugSeverity entity = new BugSeverity();
    entity.setId(severity.getId());
    entity.setName(severity.getName());
    return entity;
  }

  private BugStatus toStatusEntity(Status status) {
    BugStatus entity = new BugStatus();
    entity.setId(status.getId());
    entity.setName(status.getName());
    return entity;
  }

}
