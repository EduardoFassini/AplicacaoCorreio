package org.example.entidades

class Pacote(var state: PacoteState) {

    fun atualizarStatus(){
        state.processar(this)
    }

    fun statusRastreamento(): String {
        return  state.rastrear()
    }

}