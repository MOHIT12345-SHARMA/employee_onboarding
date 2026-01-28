package com.emp.employee_onboarding.dto.response;



import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenRefreshResponseDto {

    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";
}
