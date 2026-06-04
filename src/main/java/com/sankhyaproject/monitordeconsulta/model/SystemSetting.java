package com.sankhyaproject.monitordeconsulta.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Configurações gerais do sistema.
 * Exemplos:
 * - MAX_QUERIES_PER_DAY = 1000
 * - PROCESSING_TIMEOUT = 30
 * - MAINTENANCE_MODE = false
 */
@Entity
@Table(
        name = "system_setting",
        indexes = {
                @Index(name = "idx_system_setting_key", columnList = "setting_key")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_system_setting_key", columnNames = "setting_key")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class SystemSetting extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Chave única da configuração.
     * Exemplos: "MAX_QUERIES_PER_DAY", "JWT_EXPIRATION", "MAINTENANCE_MODE"
     */
    @Column(name = "setting_key", nullable = false, length = 100)
    private String key;

    /**
     * Valor da configuração (armazenado como String).
     * Será convertido de acordo com o tipo.
     */
    @Column(name = "setting_value", columnDefinition = "TEXT")
    private String value;

    /**
     * Tipo do valor (STRING, NUMBER, BOOLEAN, JSON).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "setting_type", nullable = false, length = 20)
    private SettingType type;

    /**
     * Descrição do que essa configuração faz.
     */
    @Column(name = "description", length = 255)
    private String description;
}