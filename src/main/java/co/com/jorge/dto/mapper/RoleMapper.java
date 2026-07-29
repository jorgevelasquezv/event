package co.com.jorge.dto.mapper;

import co.com.jorge.domain.Role;
import co.com.jorge.dto.RoleReqDto;
import co.com.jorge.dto.RoleRespDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    List<RoleRespDto> toRoleRespDtoList(List<Role> roles);
    RoleReqDto toRoleReqDto(Role role);
    Role toRole(RoleReqDto roleReqDto);
    RoleRespDto toRoleRespDto(Role role);
}
