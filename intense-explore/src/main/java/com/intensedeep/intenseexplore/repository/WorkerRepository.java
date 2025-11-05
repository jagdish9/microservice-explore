package com.intensedeep.intenseexplore.repository;

import com.intensedeep.intenseexplore.model.Worker;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WorkerRepository {
    private final SessionFactory sessionFactory;

    public WorkerRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Worker> getEmployees(int page, int size) {
        try (Session session = sessionFactory.openSession()) {
            Query<Worker> query = session.createQuery("FROM Worker ORDER BY id", Worker.class);
            query.setFirstResult(page * size); // starting row
            query.setMaxResults(size);         // page size
            return query.list();
        }
    }

    public long getTotalCount() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("SELECT COUNT(e.id) FROM Worker e", Long.class)
                    .uniqueResult();
        }
    }

    public void save(Worker emp) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(emp);
            session.getTransaction().commit();
        }
    }
}

