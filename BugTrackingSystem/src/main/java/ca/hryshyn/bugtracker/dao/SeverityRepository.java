package ca.hryshyn.bugtracker.dao;

import ca.hryshyn.bugtracker.dao.entity.BugSeverity;
import java.util.List;

public interface SeverityRepository {

  List<BugSeverity> findAll();

}
