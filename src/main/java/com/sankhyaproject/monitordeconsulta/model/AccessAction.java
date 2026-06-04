package com.sankhyaproject.monitordeconsulta.model;

/**
 * Tipos de ações que podem ser registradas nos logs.
 */
public enum AccessAction {
    /**
     * Usuário criou uma conta.
     */
    SIGN_UP,

    /**
     * Usuário fez login.
     */
    LOGIN,

    /**
     * Usuário fez logout.
     */
    LOGOUT,

    /**
     * Usuário renovou o token de acesso.
     */
    REFRESH_TOKEN,

    /**
     * Usuário transformou uma query (substituiu parâmetros).
     */
    TRANSFORM_QUERY,

    /**
     * Erro genérico (ex: formato inválido, falha na autenticação).
     */
    ERROR
}