package ca.hryshyn.bugtracker.dao.impl;

import ca.hryshyn.bugtracker.dao.BugRepository;
import ca.hryshyn.bugtracker.dao.entity.Bug;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DefaultBugRepository implements BugRepository {

  private final SessionFactory sessionFactory;

  @Override
  public List<Bug> findAll() {
    return sessionFactory.fromTransaction(session -> {
      session.enableFilter("isActive");
      return session.createSelectionQuery("from Bug", Bug.class).list();
    });
  }

  @Override
  public void save(Bug bug) {
    sessionFactory.inTransaction(session -> {
      session.persist(bug);
    });
  }

}
