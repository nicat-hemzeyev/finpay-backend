package az.company.finpay.controller;

import az.company.finpay.dto.request.ChangeUserPasswordRequest;
import az.company.finpay.dto.request.CreateUserRequest;
import az.company.finpay.dto.request.UpdateUserRequest;
import az.company.finpay.dto.response.UserAllResponse;
import az.company.finpay.dto.response.UserSummaryResponse;
import az.company.finpay.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public void create(@RequestBody CreateUserRequest request) {
        service.createUser(request);
    }

    @GetMapping("/email")
    public List<UserSummaryResponse> getByEmail(@RequestParam String email) {
       return service.getByEmail(email);
    }

    @GetMapping
    public List<UserAllResponse> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public void updateProfile(
            @PathVariable UUID id,
            @RequestBody UpdateUserRequest request) {
        service.updateProfile(id, request);
    }

    @PatchMapping("/{id}")
    public void changePassword(@PathVariable UUID id,
                               @RequestBody ChangeUserPasswordRequest request) {
        service.changePassword(id, request);
    }

    @DeleteMapping("/{id}")
    public void deactivate(@PathVariable UUID id) {
        service.deactivate(id);
    }

    @PatchMapping("/activate/{id}")
    public void activate(@PathVariable UUID id) {
        service.activate(id);
    }
}
