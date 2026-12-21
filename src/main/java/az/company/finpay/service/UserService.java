package az.company.finpay.service;

import az.company.finpay.dto.request.ChangeUserPasswordRequest;
import az.company.finpay.dto.request.CreateUserRequest;
import az.company.finpay.dto.request.UpdateUserRequest;
import az.company.finpay.dto.response.AllUserResponse;
import az.company.finpay.dto.response.PageResponse;
import az.company.finpay.dto.response.UserSummaryResponse;
import az.company.finpay.entity.UserEntity;
import az.company.finpay.exception.user.InvalidChangePasswordException;
import az.company.finpay.exception.user.UserNotFoundException;
import az.company.finpay.mapper.UserMapper;
import az.company.finpay.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    public UserService(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }


    public void createUser(CreateUserRequest request) {
        UserEntity entity = mapper.mapToEntity(request);
        repository.save(entity);
    }

    private UserEntity getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public List<UserSummaryResponse> getByEmail(String email) {
        return repository.findByEmail(email)
                .stream()
                .map(mapper::mapToSummaryResponse)
                .toList();
    }

    public PageResponse<AllUserResponse> getAll(
            int pageNumber,
            int pageSize
    ) {
        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.ASC, "id")
        );
        Page<UserEntity> page = repository.findAll(pageable);

        List<AllUserResponse> elements = page.getContent()
                .stream()
                .map(mapper::mapToResponse)
                .toList();

        return new PageResponse<>(
                elements,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext()

        );
    }

    public void updateProfile(UUID id, UpdateUserRequest request) {
        UserEntity entity = getById(id);
        entity.setFullName(request.fullName());
        entity.setPhone(request.phone());
        repository.save(entity);
    }

    public void changePassword(UUID id, ChangeUserPasswordRequest request) {
        UserEntity entity = getById(id);

        if (!request.oldPassword().equals(entity.getPassword()))
            throw new InvalidChangePasswordException("old password is incorrect");
        if (request.oldPassword().equals(request.newPassword()))
            throw new InvalidChangePasswordException("new password must differ from old password");
        if (!request.newPassword().equals(request.confirmPassword()))
            throw new InvalidChangePasswordException("passwords do not match");

        entity.setPassword(request.newPassword());
        repository.save(entity);

    }

    public void deactivate(UUID id) {
        UserEntity entity = getById(id);
        entity.setActive(false);
        repository.save(entity);
    }

    public void activate(UUID id) {
        UserEntity entity = getById(id);
        entity.setActive(true);
        repository.save(entity);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
