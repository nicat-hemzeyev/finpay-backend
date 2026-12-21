package az.company.finpay.dto.request;

public record ChangeUserPasswordRequest(
        String oldPassword,
        String newPassword,
        String confirmPassword
) {
}
