package ca.hryshyn.bugtracker.model;

import java.time.Instant;
import lombok.Data;

@Data
public class BugDto {

  private Integer id;
  private String title;
  private String description;
  private String severity;
  private String status;
  private Instant createdAt;
  private Instant updatedAt;

}
