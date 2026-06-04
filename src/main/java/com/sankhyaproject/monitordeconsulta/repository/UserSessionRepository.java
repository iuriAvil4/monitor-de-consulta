package com.sankhyaproject.monitordeconsulta.repository;

import com.sankhyaproject.monitordeconsulta.model.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface UserSessionRepository extends JpaRepository<UserSession, Long> {

    Optional<UserSession> findByRefreshTokenHashAndActiveTrue(String refreshTokenHash);

    List<UserSession> findByUserIdAndActiveTrue(Long userId);

    @Modifying
    @Query("UPDATE UserSession s SET s.active = false, s.revokedAt = :revokedAt WHERE s.user.id = :userId AND s.active = true")
    void revokeAllUserSessions(@Param("userId") Long userId, @Param("revokedAt") OffsetDateTime revokedAt);

    @Modifying
    @Query("DELETE FROM UserSession s WHERE s.expiresAt < :now")
    void deleteExpiredSessions(@Param("now") OffsetDateTime now);
}
