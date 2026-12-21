package az.company.finpay.dto.request;


public record CreateUserRequest(
        String email,
        String password,
        String fullName,
        String phone
) {
}
