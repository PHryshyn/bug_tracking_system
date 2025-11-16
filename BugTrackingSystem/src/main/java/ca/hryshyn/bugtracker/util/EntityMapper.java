package ca.hryshyn.bugtracker.util;

import ca.hryshyn.bugtracker.dao.entity.Bug;
import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import jakarta.validation.constraints.NotNull;

public interface EntityMapper {

  Bug toCreateEntity(BugCreateDTO bugCreateDTO);

  BugDto toBugDto(@NotNull Bug bug);

}
