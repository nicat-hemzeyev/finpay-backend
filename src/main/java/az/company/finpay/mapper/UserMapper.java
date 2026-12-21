package az.company.finpay.mapper;

import az.company.finpay.dto.request.CreateUserRequest;
import az.company.finpay.dto.response.AllUserResponse;
import az.company.finpay.dto.response.UserSummaryResponse;
import az.company.finpay.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity mapToEntity(CreateUserRequest request) {
        return UserEntity.builder()
                .email(request.email())
                .password(request.password())
                .fullName(request.fullName())
                .phone(request.phone())
                .build();
    }

    public AllUserResponse mapToResponse(UserEntity entity) {
        return new AllUserResponse(
                entity.getEmail(),
                entity.getFullName()
        );
    }
    public UserSummaryResponse mapToSummaryResponse(UserEntity entity){
        return new UserSummaryResponse(
                entity.getEmail(),
                entity.getFullName(),
                entity.getPhone(),
                entity.getRole()
        );
    }
}