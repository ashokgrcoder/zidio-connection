package com.zidio_connection_Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.AuthResponseDTO;
import com.zidio_connection_DTO.LoginRequestDTO;
import com.zidio_connection_DTO.UserDTO;
import com.zidio_connection_Entity.Users;
import com.zidio_connection_Repository.UserRepository;
import com.zidio_connection_Security.JWTToken;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {


    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authentcationManager;

    @Autowired
    private JWTToken jwtToken;



    public Users register (UserDTO dto) {

        Users user = new Users();

        user.setUserName(dto.getUserName());
        user.setUserEmail(dto.getUserEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        return userRepo.save(user);
    }

    public AuthResponseDTO login(LoginRequestDTO dto) {
        Authentication authentication = authentcationManager
                .authenticate(new UsernamePasswordAuthenticationToken(dto.getUserEmail(),dto.getPassword()));

        UserDetails users = (UserDetails)authentication.getPrincipal();
        String token = jwtToken.generateToken(users.getUsername(), users.getPassword());

        return new AuthResponseDTO(token,"Token got created");
    }

}
