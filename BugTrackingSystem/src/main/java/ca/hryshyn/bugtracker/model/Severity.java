package ca.hryshyn.bugtracker.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Severity {

  BLOCKER(1,"blocker"),
  CRITICAL(2, "critical"),
  MAJOR(3, "major"),
  MEDIUM(4, "medium"),
  MINOR(5, "minor");

  private final Integer id;
  private final String name;

  public static Severity fromId(Integer id) {
    for (Severity severity : Severity.values()) {
      if (severity.getId().equals(id)) {
        return severity;
      }
    }

    throw new IllegalArgumentException("Invalid severity id: " + id);
  }
}
