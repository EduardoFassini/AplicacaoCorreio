package org.example.entidades

interface PacoteState {
    fun processar(pacote: Pacote)
    fun rastrear(): String
}