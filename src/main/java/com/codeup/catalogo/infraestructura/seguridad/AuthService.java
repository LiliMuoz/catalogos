package com.codeup.catalogo.infraestructura.seguridad;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.infraestructura.dto.AuthResponseDTO;
import com.codeup.catalogo.infraestructura.dto.LoginRequestDTO;
import com.codeup.catalogo.infraestructura.dto.RegisterRequestDTO;
import com.codeup.catalogo.infraestructura.persistencia.entity.RoleEntity;
import com.codeup.catalogo.infraestructura.persistencia.entity.UserEntity;
import com.codeup.catalogo.infraestructura.persistencia.repository.RoleJpaRepository;
import com.codeup.catalogo.infraestructura.persistencia.repository.UserJpaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio de autenticación para registro y login.
 */
@Service
public class AuthService {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
    
    private final UserJpaRepository userJpaRepository;
    private final RoleJpaRepository roleJpaRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    
    public AuthService(
            UserJpaRepository userJpaRepository,
            RoleJpaRepository roleJpaRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager,
            CustomUserDetailsService userDetailsService) {
        this.userJpaRepository = userJpaRepository;
        this.roleJpaRepository = roleJpaRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
    }
    
    /**
     * Registra un nuevo usuario.
     */
    @Transactional
    public AuthResponseDTO register(RegisterRequestDTO request) {
        logger.info("Intentando registrar usuario: {}", request.getUsername());
        
        if (userJpaRepository.existsByUsername(request.getUsername())) {
            throw new DominioExcepcion("CONFLICT", "El nombre de usuario ya existe");
        }
        
        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);
        
        // Asignar rol USER por defecto
        RoleEntity userRole = roleJpaRepository.findByName("USER")
                .orElseGet(() -> {
                    RoleEntity newRole = new RoleEntity("USER");
                    return roleJpaRepository.save(newRole);
                });
        user.getRoles().add(userRole);
        
        UserEntity savedUser = userJpaRepository.save(user);
        logger.info("Usuario registrado exitosamente: {}", savedUser.getUsername());
        
        UserDetails userDetails = userDetailsService.loadUserByUsername(savedUser.getUsername());
        String token = jwtService.generateToken(userDetails);
        
        return new AuthResponseDTO(token, savedUser.getUsername());
    }
    
    /**
     * Autentica un usuario y genera un token JWT.
     */
    public AuthResponseDTO login(LoginRequestDTO request) {
        logger.info("Intentando autenticar usuario: {}", request.getUsername());
        
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            logger.warn("Credenciales inválidas para usuario: {}", request.getUsername());
            throw new BadCredentialsException("Credenciales inválidas", e);
        }
        
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtService.generateToken(userDetails);
        
        logger.info("Usuario autenticado exitosamente: {}", request.getUsername());
        return new AuthResponseDTO(token, request.getUsername());
    }
}

