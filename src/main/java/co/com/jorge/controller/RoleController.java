package co.com.jorge.controller;

import co.com.jorge.dto.RoleRespDto;
import co.com.jorge.dto.mapper.RoleMapper;
import co.com.jorge.service.IRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {
    private final IRoleService roleService;
    private final RoleMapper roleMapper;

    @GetMapping
    public List<RoleRespDto> getAllRoles() {
        return roleMapper.toRoleRespDtoList(roleService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleRespDto> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(
                roleMapper.toRoleRespDto(
                        roleService.getRoleById(id)));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<RoleRespDto> getByName(@PathVariable("name") String name) {
        return ResponseEntity.ok(
                roleMapper.toRoleRespDto(
                        roleService.getRoleByName(name)));
    }


}
