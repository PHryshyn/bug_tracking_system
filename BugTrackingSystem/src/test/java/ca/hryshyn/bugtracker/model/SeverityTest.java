package ca.hryshyn.bugtracker.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class SeverityTest {

  @Test
  public void fromId() {
    int id = 3;

    Severity result = Severity.fromId(id);

    assertThat(result, is(Severity.MAJOR));
  }

  @Test
  public void fromIdWhenNotFoundThrowException() {
    int id = 1000;

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        Severity.fromId(id));

    assertEquals("Invalid severity id: " + id, exception.getMessage());
  }

  @Test
  public void fromIdWhenIdIsNullThrowException() {
    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        Severity.fromId(null));

    assertEquals("Invalid severity id: null", exception.getMessage());
  }

}
