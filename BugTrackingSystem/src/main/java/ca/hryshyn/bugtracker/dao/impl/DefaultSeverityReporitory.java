package ca.hryshyn.bugtracker.dao.impl;

import ca.hryshyn.bugtracker.dao.SeverityRepository;
import ca.hryshyn.bugtracker.dao.entity.BugSeverity;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DefaultSeverityReporitory implements SeverityRepository {

  private final SessionFactory sessionFactory;

  @Override
  public List<BugSeverity> findAll() {
    return sessionFactory.fromTransaction(session ->
        session.createSelectionQuery("from BugSeverity", BugSeverity.class).list());
  }

}
