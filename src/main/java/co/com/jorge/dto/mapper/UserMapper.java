package co.com.jorge.dto.mapper;

import co.com.jorge.domain.Role;
import co.com.jorge.domain.User;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.security.dto.RegisterDto;
import co.com.jorge.dto.UserReqDto;
import co.com.jorge.dto.UserRespDto;
import co.com.jorge.repository.RoleRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class UserMapper {
    public static final String DEFAULT_ROLE = "USER";
    @Autowired
    protected RoleRepository roleRepository;

    public abstract UserReqDto toUserReqDto(User user);
    public abstract User toUser(UserReqDto userReqDto);
    public abstract UserRespDto toUserRespDto(User user);
    public abstract List<UserRespDto> toUserRespDto(List<User> users);
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", source = "registerDto.roles", qualifiedByName = "mapRoleStringsToRoles")
    @Mapping(target = "attendedEvents", ignore = true)
    public abstract User registerDtoToUser(RegisterDto registerDto);

    @Named("mapRoleStringsToRoles")
    public Set<Role> mapRoleStringsToRoles(Set<String> roleStrings) {
        if (roleStrings == null || roleStrings.isEmpty()) {
            return roleRepository.findByName(DEFAULT_ROLE)
                    .map(Set::of)
                    .orElseThrow(() -> new ResourceNotFountException("Default role USER not found"));
        }
        return roleStrings.stream()
                .map(roleString -> roleRepository.findByName(roleString)
                        .orElseThrow(() -> new ResourceNotFountException("Role " + roleString + " not found")))
                .collect(Collectors.toSet());
    }
}
