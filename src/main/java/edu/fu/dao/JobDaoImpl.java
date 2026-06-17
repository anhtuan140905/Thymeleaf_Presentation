package edu.fu.dao;

import edu.fu.entities.Job;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JobDaoImpl implements JobDao {

    private final SessionFactory sessionFactory;

    @Override
    @Transactional(readOnly = true)
    public List<Job> findAllJobs() {
        Session session = sessionFactory.getCurrentSession();
        Query<Job> query = session.createQuery("SELECT j FROM Job j JOIN FETCH j.department", Job.class);
        return query.getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public Job findById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Job.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Job> findByTitle(String keyword) {
        Session session = sessionFactory.getCurrentSession();
        Query<Job> query = session.createQuery(
                "SELECT j FROM Job j JOIN FETCH j.department WHERE j.title LIKE :kw", Job.class);
        query.setParameter("kw", "%" + keyword + "%");
        return query.getResultList();
    }

    @Override
    @Transactional
    public Job createJob(Job job) {
        sessionFactory.getCurrentSession().persist(job);
        return job;
    }

    @Override
    @Transactional
    public Job update(Job job) {
        return (Job) sessionFactory.getCurrentSession().merge(job);
    }

    @Override
    @Transactional
    public void delete(Job job) {
        if (job != null) {
            sessionFactory.getCurrentSession().remove(job);
        }
    }
}