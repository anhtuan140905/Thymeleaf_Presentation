package edu.fu.dao;

import edu.fu.entities.User;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository("UserDao")
@RequiredArgsConstructor
public class UserDaoImpl implements UserDao {
    private final SessionFactory sessionFactory;

    @Override
    public Optional<User> findByUsernameWithRole(String username) {
        Session session = sessionFactory.openSession();
        TypedQuery<User> query = session.createQuery("SELECT u FROM User u JOIN FETCH u.role where u.email=:username", User.class);
        query.setParameter("username", username);
        return query.getResultList().stream().findFirst();
    }
}
