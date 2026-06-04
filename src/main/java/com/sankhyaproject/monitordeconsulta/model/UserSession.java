package com.sankhyaproject.monitordeconsulta.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

/**
 * Representa uma sessão de usuário (armazena refresh tokens).
 *
 * SEGURANÇA:
 * - Guarde HASH do refresh token (SHA-256), não o token em texto plano.
 * - Cada usuário pode ter múltiplas sessões ativas (PC + celular).
 * - Implemente rotação de tokens e revogação.
 */
@Entity
@Table(
        name = "user_session",
        indexes = {
                @Index(name = "idx_user_session_user_active", columnList = "user_id, active"),
                @Index(name = "idx_user_session_expires", columnList = "expires_at"),
                @Index(name = "idx_user_session_hash", columnList = "refresh_token_hash")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_session_refresh_hash", columnNames = "refresh_token_hash")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"user", "refreshTokenHash"})
public class UserSession extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Usuário dono desta sessão.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_session_user"))
    private AppUser user;

    /**
     * Hash SHA-256 do refresh token.
     * NUNCA armazene o token em texto plano!
     *
     * Exemplo de geração:
     * String hash = DigestUtils.sha256Hex(refreshToken);
     */
    @Column(name = "refresh_token_hash", nullable = false, length = 128)
    private String refreshTokenHash;

    /**
     * Se a sessão está ativa ou foi revogada.
     */
    @Column(name = "active", nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Quando o token foi emitido.
     */
    @Column(name = "issued_at", nullable = false)
    private OffsetDateTime issuedAt;

    /**
     * Quando o token expira.
     */
    @Column(name = "expires_at", nullable = false)
    private OffsetDateTime expiresAt;

    /**
     * Quando o token foi revogado (null se ainda ativo).
     */
    @Column(name = "revoked_at")
    private OffsetDateTime revokedAt;

    /**
     * IP de onde a sessão foi criada.
     */
    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    /**
     * User-Agent do cliente que criou a sessão.
     */
    @Column(name = "user_agent", length = 500)
    private String userAgent;
}