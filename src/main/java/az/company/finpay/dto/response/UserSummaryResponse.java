package az.company.finpay.dto.response;

import az.company.finpay.entity.enums.UserRole;

public record UserSummaryResponse(
        String email,
        String fullName,
        String phone,
        UserRole role
) {
}
