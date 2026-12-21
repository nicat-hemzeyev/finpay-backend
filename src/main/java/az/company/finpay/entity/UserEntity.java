package az.company.finpay.entity;

import az.company.finpay.entity.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    @EqualsAndHashCode.Include
    UUID id;
    @Column(name = "email", nullable = false, unique = true,updatable = false, length = 50)
    String email;
    @Column(name = "password", nullable = false, length = 64)
    String password;
    @Column(name = "full_name", nullable = false, length = 50)
    String fullName;
    @Column(name = "phone", unique = true, length = 20)
    String phone;
    @Column(name = "role", nullable = false, length = 20)
    @Enumerated(value = EnumType.STRING)
    @Builder.Default
    UserRole role = UserRole.USER;
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    boolean active = true;
    @Column(name = "created_at", nullable = false, updatable = false)
    LocalDateTime createdAt;
    @Column(name = "updated_at", updatable = false)
    LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
