package saran.spring.banking.dto;

import lombok.Builder;

@Builder
public record UserRequest(
        String fullName,
        String email,
        String password,
        String phoneNumber
) {
}
