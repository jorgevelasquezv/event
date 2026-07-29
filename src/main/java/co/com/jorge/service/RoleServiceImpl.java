package co.com.jorge.service;

import co.com.jorge.domain.Role;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService{
    private final RoleRepository roleRepository;

    @Override
    public Role getRoleById(Long id) {
        return roleRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFountException("Role not found with id: " + id));
    }

    @Override
    public Role getRoleByName(String name) {
        return roleRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFountException("Role not found with name: " + name));
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Role updateRole(Long id, Role role) {
        var existingRole = this.getRoleById(id);
        return roleRepository.save(role.toBuilder()
                .id(existingRole.getId())
                .build());
    }

    @Override
    public void deleteRoleById(Long id) {
        roleRepository.delete(this.getRoleById(id));
    }
}
