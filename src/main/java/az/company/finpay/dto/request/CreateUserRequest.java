package az.company.finpay.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @Email
        @Size(max = 50, message = "email must be most 50 character")
        @NotNull(message = "email can not be null")
        String email,
        @Size(min = 8, max = 64, message = "password is between 8 and 64 characters")
        @NotBlank(message = "password can not be blank")
        String password,
        @Size(max = 50, message = "full name must be most 50 character")
        @NotBlank(message = "full name can not be blank")
        String fullName,
        @Size(max = 20, message = "phone must be most 20 character")
        String phone
) {
}
