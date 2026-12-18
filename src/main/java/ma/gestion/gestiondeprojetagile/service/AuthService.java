package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.LoginRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.RegisterRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.AuthResponse;
import ma.gestion.gestiondeprojetagile.entity.User;
import ma.gestion.gestiondeprojetagile.exception.BadRequestException;
import ma.gestion.gestiondeprojetagile.repository.UserRepository;
import ma.gestion.gestiondeprojetagile.security.CustomUserDetails;
import ma.gestion.gestiondeprojetagile.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username déjà utilisé");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email déjà utilisé");
        }

        User user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .nom(request.nom())
                .prenom(request.prenom())
                .email(request.email())
                .build();

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(user);

        return new AuthResponse(token, "Bearer");
    }
}