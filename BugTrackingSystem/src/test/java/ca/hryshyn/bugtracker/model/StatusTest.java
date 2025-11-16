package ca.hryshyn.bugtracker.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class StatusTest {

  @Test
  public void fromId() {
    int id = 3;

    Status result = Status.fromId(id);

    assertThat(result, is(Status.OPEN));
  }

  @Test
  public void fromIdWhenNotFoundThrowException() {
    int id = 1000;

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        Status.fromId(id));

    assertEquals("Invalid status id: " + id, exception.getMessage());
  }

  @Test
  public void fromIdWhenIdIsNullThrowException() {
    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        Status.fromId(null));

    assertEquals("Invalid status id: null", exception.getMessage());
  }

}
