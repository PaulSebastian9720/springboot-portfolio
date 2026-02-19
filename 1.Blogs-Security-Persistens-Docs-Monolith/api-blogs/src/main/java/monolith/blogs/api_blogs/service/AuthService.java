package monolith.blogs.api_blogs.service;

import monolith.blogs.api_blogs.dto.request.LoginRequest;
import monolith.blogs.api_blogs.dto.request.RegisterRequest;
import monolith.blogs.api_blogs.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
}
