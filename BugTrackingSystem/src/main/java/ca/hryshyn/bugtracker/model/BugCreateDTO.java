package ca.hryshyn.bugtracker.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BugCreateDTO {

  @Size(max = 255, min = 3, message = "Invalid title. Size should be between 3 to 20.")
  @NotEmpty(message = "Please enter bug title.")
  private String title;

  @Size(max = 1000, min = 3, message = "Invalid description. Size should be between 3 to 20.")
  @NotEmpty(message = "Please enter bug description.")
  private String description;

  @NotNull(message = "Severity must be not null.")
  private Severity severity;

}
