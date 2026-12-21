package az.company.finpay.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @Size(max = 50, message = "full name must be most 50 character")
        @NotBlank(message = "full name can not be blank")
        String fullName,
        @Size(max = 20, message = "phone must be most 20 character")
        String phone
) {
}
