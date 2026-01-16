package com.example.meu_primeiro_springboot.model;


import jakarta.persistence.*;
import org.springframework.transaction.reactive.GenericReactiveTransaction;

import java.util.Date;

@Entity
@Table(name = "query_sessions")
public class QuerySessions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id")
    private Long user_id;

    @Column(nullable = true)
    private Date created_at;



}
