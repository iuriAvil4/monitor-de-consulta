package com.sankhyaproject.monitordeconsulta.repository;

import com.sankhyaproject.monitordeconsulta.model.AccessAction;
import com.sankhyaproject.monitordeconsulta.model.AccessLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface AccessLogRepository extends JpaRepository<AccessLog, Long> {

    Page<AccessLog> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    List<AccessLog> findByActionAndSuccessOrderByCreatedAtDesc(AccessAction action, Boolean success, Pageable pageable);

    @Query("SELECT COUNT(l) FROM AccessLog l WHERE l.user.id = :userId AND l.action = :action AND l.createdAt >= :since")
    long countUserActionsSince(
            @Param("userId") Long userId,
            @Param("action") AccessAction action,
            @Param("since") OffsetDateTime since
    );

}
