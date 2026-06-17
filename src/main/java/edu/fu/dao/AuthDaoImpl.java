package edu.fu.dao;

import edu.fu.entities.User;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class AuthDaoImpl implements AuthDao{

    private final SessionFactory sessionFactory;

//    @Override
//    public User login(String email, String password) {
//        Session session = sessionFactory.openSession();
//        return (User) session.createQuery("from User where email=:email AND passwordHash=:password").setParameter("email", email).setParameter("password", password).getSingleResult();
//
//    }

    @Override
    @Transactional
    public User register(User user) {
        sessionFactory
                .getCurrentSession()
                .persist(user);

        return user;
    }
}
