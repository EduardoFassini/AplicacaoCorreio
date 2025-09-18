package org.example.entidades.states

import org.example.entidades.Pacote
import org.example.entidades.PacoteState

class EmTransito: PacoteState {

    override fun processar(pacote: Pacote) {
        println("Fim do transporte, pressione ENTER para deixar pacote no local de entrega")
        pacote.state = Entregue()
    }

    override fun rastrear(): String {
        return "Pacote está em trânsito."
    }


}