package az.company.finpay.dto.request;

public record UpdateUserRequest(
        String fullName,
        String phone
) {
}
