package com.mapiaeng.marciano.model

/**
 * Representa um comando já enviado ao robô, guardado no histórico.
 * Guarda informação suficiente para reenviar exatamente o mesmo comando.
 */
sealed class ComandoHistorico {

    /** Texto exibido na lista de histórico. */
    abstract val descricao: String

    /** Comando de texto simples (ex.: "Olá MARCIANO", "agir", "Como vai?"). */
    data class Texto(val comando: String) : ComandoHistorico() {
        override val descricao: String
            get() = if (comando.isBlank()) "(mensagem vazia)" else comando
    }

    /** Operação matemática (ex.: somar 2 e 3). */
    data class Operacao(
        val operacao: String,
        val operando1: Double,
        val operando2: Double
    ) : ComandoHistorico() {
        override val descricao: String
            get() {
                val simbolo = when (operacao) {
                    "some" -> "+"
                    "subtraia" -> "-"
                    "multiplique" -> "×"
                    "divida" -> "÷"
                    else -> "?"
                }
                return "$operando1 $simbolo $operando2"
            }
    }
}
