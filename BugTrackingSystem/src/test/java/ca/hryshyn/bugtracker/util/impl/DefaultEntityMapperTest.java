package ca.hryshyn.bugtracker.util.impl;

import static ca.hryshyn.bugtracker.model.Severity.MAJOR;
import static ca.hryshyn.bugtracker.model.Severity.MINOR;
import static ca.hryshyn.bugtracker.model.Status.NEW;
import static ca.hryshyn.bugtracker.model.Status.REJECTED;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import ca.hryshyn.bugtracker.dao.entity.Bug;
import ca.hryshyn.bugtracker.dao.entity.BugSeverity;
import ca.hryshyn.bugtracker.dao.entity.BugStatus;
import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import ca.hryshyn.bugtracker.model.Severity;
import ca.hryshyn.bugtracker.model.Status;
import ca.hryshyn.bugtracker.util.EntityMapper;
import java.time.Instant;
import org.junit.jupiter.api.Test;

public class DefaultEntityMapperTest {

  private final static String TITLE = "Title";
  private final static String DESCRIPTION = "Description";

  private final EntityMapper entityMapper = new DefaultEntityMapper();

  @Test
  public void toCreateEntity() {
    BugCreateDTO bugCreateDTO = createBugCreateDTO();

    Bug result = entityMapper.toCreateEntity(bugCreateDTO);

    assertThat(result, is(createNewBug()));
  }

  @Test
  public void toBugDto() {
    Bug bug = createBug();

    BugDto result = entityMapper.toBugDto(bug);

    assertThat(result.getId(), is(bug.getId()));
    assertThat(result.getTitle(), is(bug.getTitle()));
    assertThat(result.getDescription(), is(bug.getDescription()));
    assertThat(result.getStatus(), is(bug.getBugStatus().getName()));
    assertThat(result.getSeverity(), is(bug.getBugSeverity().getName()));
    assertThat(result.getCreatedAt(), is(bug.getCreatedAt()));
    assertThat(result.getUpdatedAt(), is(bug.getUpdatedAt()));
  }


  private BugCreateDTO createBugCreateDTO() {
    BugCreateDTO bugCreateDTO = new BugCreateDTO();
    bugCreateDTO.setTitle(TITLE);
    bugCreateDTO.setDescription(DESCRIPTION);
    bugCreateDTO.setSeverity(MAJOR);
    return bugCreateDTO;
  }

  private Bug createNewBug() {
    Bug bug = new Bug();
    bug.setTitle(TITLE);
    bug.setDescription(DESCRIPTION);
    bug.setBugSeverity(createBugSeverity(MAJOR));
    bug.setBugStatus(createBugStatus(NEW));
    return bug;
  }

  private Bug createBug() {
    Bug bug = new Bug();
    bug.setId(1);
    bug.setTitle(TITLE);
    bug.setDescription(DESCRIPTION);
    bug.setBugSeverity(createBugSeverity(MINOR));
    bug.setBugStatus(createBugStatus(REJECTED));
    bug.setCreatedAt(Instant.now());
    bug.setUpdatedAt(Instant.now().plusSeconds(10));
    return bug;
  }


  private BugSeverity createBugSeverity(Severity severity) {
    BugSeverity bugSeverity = new BugSeverity();
    bugSeverity.setId(severity.getId());
    bugSeverity.setName(severity.getName());
    return bugSeverity;
  }

  private BugStatus createBugStatus(Status status) {
    BugStatus bugStatus = new BugStatus();
    bugStatus.setId(status.getId());
    bugStatus.setName(status.getName());
    return bugStatus;
  }

}
