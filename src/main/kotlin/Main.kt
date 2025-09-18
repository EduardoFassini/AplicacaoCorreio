package org.example

import entidades.states.Coletado
import org.example.entidades.Pacote

fun main() {

    val pacote = Pacote(Coletado())
    println("")

    repeat(3){
        println(" Status: ${pacote.statusRastreamento()}")
        pacote.atualizarStatus()
        readln()
        println("")
    }

}