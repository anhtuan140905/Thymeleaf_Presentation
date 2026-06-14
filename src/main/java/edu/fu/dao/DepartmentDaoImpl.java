package edu.fu.dao;

import edu.fu.entities.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DepartmentDaoImpl implements DepartmentDao {
    @Autowired
    private final SessionFactory sessionFactory;

    //Tương đương với @RequiredArgsConsstructor
//    public DepartmentDaoImpl(SessionFactory sessionFactory) {
//        this.sessionFactory = sessionFactory;
//    }

    @Override
    public Department findById(long id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Department.class, id);
    }

    @Override
    public List<Department> findByName(String name) {
        Session session = sessionFactory.getCurrentSession();

        Query<Department> query =
                session.createNamedQuery("findDepartmentByName", Department.class);

        query.setParameter("name", name);

        return query.getResultList();
    }

    @Override
    @Transactional
    public Department create(Department department) {
        sessionFactory
                .getCurrentSession()
                .persist(department);

        return department;
    }

    @Override
    public Department update(Department department) {

        Session session = sessionFactory.getCurrentSession();
        session.merge(department);
        return department;
    }

    @Override
    public void delete(Long id) {

    }

    @Override
    @Transactional
    public List<Department> findAll() {
        Session session = sessionFactory.getCurrentSession();
        Query<Department> query =
                session.createNamedQuery("findAll", Department.class);
        return query.getResultList();

    }
}
