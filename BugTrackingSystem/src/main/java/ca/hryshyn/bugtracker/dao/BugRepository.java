package ca.hryshyn.bugtracker.dao;

import ca.hryshyn.bugtracker.dao.entity.Bug;
import java.util.List;

public interface BugRepository {

  List<Bug> findAll();

  void save(Bug bug);

}
