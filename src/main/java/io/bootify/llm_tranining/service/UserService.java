package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Role;
import io.bootify.llm_tranining.domain.Team;
import io.bootify.llm_tranining.domain.User;
import io.bootify.llm_tranining.model.UserDTO;
import io.bootify.llm_tranining.repos.RoleRepository;
import io.bootify.llm_tranining.repos.TeamRepository;
import io.bootify.llm_tranining.repos.UserRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final TeamRepository teamRepository;
    private final RoleRepository roleRepository;

    public UserService(final UserRepository userRepository, final TeamRepository teamRepository,
            final RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.teamRepository = teamRepository;
        this.roleRepository = roleRepository;
    }

    public List<UserDTO> findAll() {
        final List<User> users = userRepository.findAll(Sort.by("id"));
        return users.stream()
                .map(user -> mapToDTO(user, new UserDTO()))
                .toList();
    }

    public UserDTO get(final Integer id) {
        return userRepository.findById(id)
                .map(user -> mapToDTO(user, new UserDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final UserDTO userDTO) {
        final User user = new User();
        mapToEntity(userDTO, user);
        return userRepository.save(user).getId();
    }

    public void update(final Integer id, final UserDTO userDTO) {
        final User user = userRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(userDTO, user);
        userRepository.save(user);
    }

    public void delete(final Integer id) {
        userRepository.deleteById(id);
    }

    private UserDTO mapToDTO(final User user, final UserDTO userDTO) {
        userDTO.setId(user.getId());
        userDTO.setFullName(user.getFullName());
        userDTO.setPhone(user.getPhone());
        userDTO.setAddress(user.getAddress());
        userDTO.setUsername(user.getUsername());
        userDTO.setPassword(user.getPassword());
        userDTO.setDescription(user.getDescription());
        userDTO.setIsActive(user.getIsActive());
        userDTO.setTitle(user.getTitle());
        userDTO.setPosition(user.getPosition());
        userDTO.setTeam(user.getTeam() == null ? null : user.getTeam().getId());
        userDTO.setRole(user.getRole() == null ? null : user.getRole().getId());
        return userDTO;
    }

    private User mapToEntity(final UserDTO userDTO, final User user) {
        user.setFullName(userDTO.getFullName());
        user.setPhone(userDTO.getPhone());
        user.setAddress(userDTO.getAddress());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setDescription(userDTO.getDescription());
        user.setIsActive(userDTO.getIsActive());
        user.setTitle(userDTO.getTitle());
        user.setPosition(userDTO.getPosition());
        final Team team = userDTO.getTeam() == null ? null : teamRepository.findById(userDTO.getTeam())
                .orElseThrow(() -> new NotFoundException("team not found"));
        user.setTeam(team);
        final Role role = userDTO.getRole() == null ? null : roleRepository.findById(userDTO.getRole())
                .orElseThrow(() -> new NotFoundException("role not found"));
        user.setRole(role);
        return user;
    }

}
