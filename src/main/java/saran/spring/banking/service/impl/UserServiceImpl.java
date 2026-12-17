package saran.spring.banking.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import saran.spring.banking.dto.UserRequest;
import saran.spring.banking.dto.UserResponse;
import saran.spring.banking.entity.User;
import saran.spring.banking.repository.UserRepository;
import saran.spring.banking.service.UserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = new User();
        user.setFullName(userRequest.fullName());
        user.setEmail(userRequest.email (http://userrequest.email/)());
        user.setPassword(userRequest.password());
        user.setPhoneNumber(userRequest.phoneNumber());
        user.setCreatedAt(LocalDateTime.now (http://localdatetime.now/)());

        return UserResponse.fromUserEntity(userRepository.save (http://userrepository.save/)(user));
    }

    @Override
    public List<UserResponse> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::fromUserEntity)
                .toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        return UserResponse.fromUserEntity(findUserById(id));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        User existingUser = findUserById(id);
        existingUser.setFullName(userRequest.fullName());
        existingUser.setEmail(userRequest.email (http://userrequest.email/)());
        existingUser.setPassword(userRequest.password());
        existingUser.setPhoneNumber(userRequest.phoneNumber());

        return UserResponse.fromUserEntity(userRepository.save (http://userrepository.save/)(existingUser));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.delete(findUserById(id));
    }

    private User findUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User not found with id: " + id
        ));
    }
}
