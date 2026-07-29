package co.com.jorge.service;

import co.com.jorge.domain.Role;

import java.util.List;

public interface IRoleService {
    Role getRoleById(Long id);
    Role getRoleByName(String name);
    List<Role> getAllRoles();
    Role createRole(Role role);
    Role updateRole(Long id, Role role);
    void deleteRoleById(Long id);
}
