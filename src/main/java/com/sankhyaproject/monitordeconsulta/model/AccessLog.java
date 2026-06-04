package com.sankhyaproject.monitordeconsulta.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Registra ações dos usuários no sistema.
 *
 * IMPORTANTE: NÃO armazena queries, parâmetros ou dados do Sankhya.
 * Guarda apenas: tipo de ação, sucesso/falha, métricas genéricas e mensagens não-sensíveis.
 */
@Entity
@Table(
        name = "access_log",
        indexes = {
                @Index(name = "idx_access_log_user_created", columnList = "user_id, created_at"),
                @Index(name = "idx_access_log_action", columnList = "action"),
                @Index(name = "idx_access_log_success", columnList = "success")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "user")
public class AccessLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Usuário que executou a ação.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_access_log_user"))
    private AppUser user;

    /**
     * Tipo de ação executada (LOGIN, TRANSFORM_QUERY, etc).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "action", nullable = false, length = 40)
    private AccessAction action;

    /**
     * Mensagem NÃO-SENSÍVEL sobre a ação.
     * Exemplos permitidos: "Formato inválido", "Faltam parâmetros", "Sucesso"
     * NUNCA armazene: queries, parâmetros, IDs de produtos, etc.
     */
    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    /**
     * Se a ação foi bem-sucedida ou não.
     */
    @Column(name = "success", nullable = false)
    private Boolean success;

    /**
     * Quantidade de parâmetros substituídos (métrica segura).
     * Exemplo: 14 parâmetros foram substituídos.
     */
    @Column(name = "param_count")
    private Integer paramCount;

    /**
     * Tempo de processamento em milissegundos (métrica segura).
     * Útil para monitorar performance.
     */
    @Column(name = "processing_time_ms")
    private Long processingTimeMs;

    /**
     * Endereço IP de onde veio a requisição.
     * Suporta IPv4 e IPv6 (máximo 45 caracteres).
     */
    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    /**
     * User-Agent do navegador/cliente.
     */
    @Column(name = "user_agent", length = 500)
    private String userAgent;
}