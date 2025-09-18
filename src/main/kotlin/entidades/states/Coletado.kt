package entidades.states;

import org.example.entidades.Pacote
import org.example.entidades.PacoteState
import org.example.entidades.states.EmTransito

class Coletado : PacoteState{

    override fun processar(pacote: Pacote) {
        println("Processando pacote coletado, pressione ENTER para enviar para transporte")
        pacote.state = EmTransito()
    }

    override fun rastrear(): String {
        return "Pacote coletado, aguardando transporte"
    }

}
