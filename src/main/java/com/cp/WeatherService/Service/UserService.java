package com.cp.WeatherService.Service;

import com.cp.WeatherService.Entity.RegisterUserRequest;
import com.cp.WeatherService.Entity.UserResponse;
import com.cp.WeatherService.Entity.Users;
import com.cp.WeatherService.Repository.UserDetailsRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserDetailsRepository userDetailsRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserDetailsRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        this.userDetailsRepository = userDetailsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterUserRequest registerUserRequest) {

        //TODO check if user is already present
        if (userDetailsRepository.findByUsername(registerUserRequest.getUsername()).isPresent()) {
            throw new RuntimeException("User Already Exist");
        }
        //TODO encode password in request
        Users users = new Users();

        users.setUsername(registerUserRequest.getUsername());
        users.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        users.setRole(registerUserRequest.getRole());
        //TODO save user
        Users savedUser = userDetailsRepository.save(users);
        return new UserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole().name());
    }
}
