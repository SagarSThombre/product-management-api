package com.productapi.product_api.controller;
import com.productapi.product_api.dto.LoginResponse;
import com.productapi.product_api.service.RefreshTokenService;
import com.productapi.product_api.entity.RefreshToken;
import com.productapi.product_api.dto.AuthRequest;
import com.productapi.product_api.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import com.productapi.product_api.dto.RefreshRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import com.productapi.product_api.dto.RegisterRequest;
import com.productapi.product_api.entity.User;
import com.productapi.product_api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final RefreshTokenService refreshTokenService;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req){

        if(userRepo.findByUsername(req.getUsername()).isPresent()){
            return "Username already exists";
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole());

        userRepo.save(user);

        return "User registered successfully";
    }
    @PostMapping("/refresh")
    public LoginResponse refreshToken(@RequestBody RefreshRequest request) {

        // Validate existing refresh token
        var refreshToken = refreshTokenService.verifyExpiration(
                request.getRefreshToken()
        );

        String username = refreshToken.getUser().getUsername();

        // Generate new access token
        String newAccessToken = jwtUtil.generateToken(username);

        // Generate new refresh token (rotation)
        var newRefreshToken =
                refreshTokenService.createRefreshToken(username);

        return new LoginResponse(
                newAccessToken,
                newRefreshToken.getToken()
        );
    }
    @PostMapping("/login")
    public LoginResponse login(@RequestBody AuthRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String accessToken = jwtUtil.generateToken(request.getUsername());

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(request.getUsername());

        return new LoginResponse(
                accessToken,
                refreshToken.getToken()
        );
    }
}
