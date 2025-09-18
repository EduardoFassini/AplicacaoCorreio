package org.example.entidades.states

import org.example.entidades.Pacote
import org.example.entidades.PacoteState

class Entregue: PacoteState {

    override fun processar(pacote: Pacote) {
        println("Pacote já entregue, pressione ENTER para confirmar")
        pacote.state = EmTransito()
    }

    override fun rastrear(): String {
        return "Pacote entregue com sucesso"
    }

}