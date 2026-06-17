package edu.fu.dao;

import edu.fu.entities.Role;
import edu.fu.entities.RoleName;

public interface RoleDao {
    Role findRoleByName(RoleName name);
}
