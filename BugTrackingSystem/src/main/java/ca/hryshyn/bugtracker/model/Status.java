package ca.hryshyn.bugtracker.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Status {

  NEW(1, "New"),
  ASSIGNED(2, "Assigned"),
  OPEN(3, "Open"),
  FIXED(4,"Fixed"),
  RETEST(5, "Retest"),
  VERIFIED(6, "Verified"),
  CLOSED(7,"Closed"),
  REJECTED(8, "Rejected"),
  DUPLICATE(9, "Duplicate"),
  DEFFERED(10, "Deffered"),
  NOT_A_BUG(11, "Not a bug");

  private final Integer id;
  private final String name;

  public static Status fromId(Integer id) {
    for (Status status : Status.values()) {
      if (status.getId().equals(id)) {
        return status;
      }
    }

    throw new IllegalArgumentException("Invalid status id: " + id);
  }

}
