package edu.fu.dao;

import edu.fu.entities.Job;
import edu.fu.entities.Role;
import edu.fu.entities.RoleName;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RoleDaoImpl implements RoleDao {
    private final SessionFactory sessionFactory;
    @Override
    public Role findRoleByName(RoleName name) {
        Session session = sessionFactory.openSession();
        Query query = session.createQuery("from Role where roleName=:name");
        query.setParameter("name", name);
        return  (Role) query.getSingleResult();
    }
}
