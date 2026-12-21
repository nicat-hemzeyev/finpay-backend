package az.company.finpay.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangeUserPasswordRequest(
        @Size(min = 8, max = 64, message = "old password is incorrect")
        @NotBlank(message = "old password is incorrect")
        String oldPassword,
        @Size(min = 8, max = 64, message = "new password between 8 and 64 character")
        @NotBlank(message = "new password can not be blank")
        String newPassword,
        @Size(min = 8, max = 64, message = "confirm password is incorrect")
        @NotBlank(message = "confirm password is incorrect")
        String confirmPassword
) {
}
