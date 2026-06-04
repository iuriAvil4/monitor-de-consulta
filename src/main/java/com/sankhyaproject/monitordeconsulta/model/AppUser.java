package com.sankhyaproject.monitordeconsulta.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.*;

@Entity
@Table(
        name = "app_user",
        indexes = {
                @Index(name = "ix_app_user_email", columnList = "email")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_app_user_email", columnNames = "email")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false, length = 150)
    private String name;

    @Column(name="email", nullable = false, length = 255)
    private String email;

    // Armazene sempre hash (BCrypt), nunca senha em texto puro.
    @Column(name="password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name="role", nullable = false, length = 30)
    private Role role;

    @Column(name="active", nullable = false)
    private Boolean active;

    // Opcional (útil para auditoria sem sensibilidade)
    @Column(name="last_login_at")
    private OffsetDateTime lastLoginAt;
}