package ca.hryshyn.bugtracker.service.impl;

import static ca.hryshyn.bugtracker.model.Status.NEW;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ca.hryshyn.bugtracker.dao.BugRepository;
import ca.hryshyn.bugtracker.dao.SeverityRepository;
import ca.hryshyn.bugtracker.dao.entity.Bug;
import ca.hryshyn.bugtracker.dao.entity.BugSeverity;
import ca.hryshyn.bugtracker.dao.entity.BugStatus;
import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import ca.hryshyn.bugtracker.model.Severity;
import ca.hryshyn.bugtracker.util.impl.DefaultEntityMapper;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class DefaultBugTrackingServiceTest {

  @Mock
  private SeverityRepository severityRepository;
  @Mock
  private BugRepository bugRepository;

  private DefaultBugTrackingService service;

  @BeforeEach
  public void init() {
    service = new DefaultBugTrackingService(severityRepository, bugRepository, new DefaultEntityMapper());
  }

  @Test
  public void submit() {
    BugCreateDTO dto = createBugCreateDTO("title", "description", Severity.MEDIUM);
    Bug bug = createNewBug(dto);
    Mockito.doNothing().when(bugRepository).save(bug);

    service.submit(dto);

    Mockito.verify(bugRepository).save(bug);
    Mockito.verifyNoMoreInteractions(bugRepository);
    Mockito.verifyNoInteractions(severityRepository);
  }


  @Test
  public void findAllBugDtosWhenBugsIsEmptyReturnsEmpty() {
    List<Bug> bugs = List.of();
    Mockito.when(bugRepository.findAll()).thenReturn(bugs);

    List<BugDto> results = service.findAllBugDtos();

    assertTrue(results.isEmpty());
    Mockito.verify(bugRepository).findAll();
    Mockito.verifyNoMoreInteractions(bugRepository);
    Mockito.verifyNoInteractions(severityRepository);
  }


  @Test
  public void findAllBugDtos() {
    Bug bug1 = createBug(1, "title1", "description1");
    bug1.setBugStatus(createBugStatus(2, "Assigned"));
    bug1.setBugSeverity(createBugSeverity(4, "medium"));
    Bug bug2 = createBug(2, "title2", "description2");
    bug2.setBugStatus(createBugStatus(3, "Open"));
    bug2.setBugSeverity(createBugSeverity(5, "minor"));
    List<Bug> bugs = List.of(bug1, bug2);
    Mockito.when(bugRepository.findAll()).thenReturn(bugs);

    List<BugDto> results = service.findAllBugDtos();

    assertThat(results.size(), is(bugs.size()));
    assertThat(results, containsInAnyOrder(convertToDto(bug1), convertToDto(bug2)));
    Mockito.verify(bugRepository).findAll();
    Mockito.verifyNoMoreInteractions(bugRepository);
    Mockito.verifyNoInteractions(severityRepository);
  }


  @Test
  public void findSeveritiesWhenEmptyReturnsEmptyList() {
    List<BugSeverity> bugSeverities = List.of();
    Mockito.when(severityRepository.findAll()).thenReturn(bugSeverities);

    List<Severity> results = service.findSeverities();

    assertTrue(results.isEmpty());
    Mockito.verify(severityRepository).findAll();
    Mockito.verifyNoMoreInteractions(severityRepository);
    Mockito.verifyNoInteractions(bugRepository);
  }

  @Test
  public void findSeverities() {
    List<BugSeverity> bugSeverities = List.of(
        createBugSeverity(1, "blocker"),
        createBugSeverity(2, "critical"),
        createBugSeverity(3, "major"));
    Mockito.when(severityRepository.findAll()).thenReturn(bugSeverities);

    List<Severity> results = service.findSeverities();

    assertThat(results.size(), is(bugSeverities.size()));
    assertThat(results, containsInAnyOrder(Severity.BLOCKER, Severity.CRITICAL, Severity.MAJOR));
    Mockito.verify(severityRepository).findAll();
    Mockito.verifyNoMoreInteractions(severityRepository);
    Mockito.verifyNoInteractions(bugRepository);
  }


  private BugCreateDTO createBugCreateDTO(String title, String description, Severity severity) {
    BugCreateDTO bugCreateDTO = new BugCreateDTO();
    bugCreateDTO.setTitle(title);
    bugCreateDTO.setDescription(description);
    bugCreateDTO.setSeverity(severity);
    return bugCreateDTO;
  }

  private Bug createNewBug(BugCreateDTO bugCreateDTO) {
    Bug bug = new Bug();
    bug.setTitle(bugCreateDTO.getTitle());
    bug.setDescription(bugCreateDTO.getDescription());

    var severity = new BugSeverity();
    severity.setId(bugCreateDTO.getSeverity().getId());
    severity.setName(bugCreateDTO.getSeverity().getName());
    bug.setBugSeverity(severity);

    var status = new BugStatus();
    status.setId(NEW.getId());
    status.setName(NEW.getName());
    bug.setBugStatus(status);

    return bug;
  }

  private Bug createBug(Integer id, String title, String description) {
    Bug bug = new Bug();
    bug.setId(id);
    bug.setTitle(title);
    bug.setDescription(description);
    bug.setCreatedAt(Instant.now());
    bug.setUpdatedAt(Instant.now().plusSeconds(10));
    return bug;
  }

  private BugSeverity createBugSeverity(Integer id, String name) {
    BugSeverity bugSeverity = new BugSeverity();
    bugSeverity.setId(id);
    bugSeverity.setName(name);
    return bugSeverity;
  }

  private BugStatus createBugStatus(Integer id, String name) {
    BugStatus bugStatus = new BugStatus();
    bugStatus.setId(id);
    bugStatus.setName(name);
    return bugStatus;
  }

  private BugDto convertToDto(Bug bug) {
    BugDto bugDto = new BugDto();
    bugDto.setId(bug.getId());
    bugDto.setTitle(bug.getTitle());
    bugDto.setDescription(bug.getDescription());
    bugDto.setStatus(bug.getBugStatus().getName());
    bugDto.setSeverity(bug.getBugSeverity().getName());
    bugDto.setCreatedAt(bug.getCreatedAt());
    bugDto.setUpdatedAt(bug.getUpdatedAt());
    return bugDto;
  }

}
