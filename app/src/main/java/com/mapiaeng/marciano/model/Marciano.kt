package com.mapiaeng.marciano.model

/**
 * Interface funcional (SAM) que define uma ação personalizada do robô.
 * Equivalente à MarcianoInterface do enunciado.
 */
fun interface MarcianoInterface {
    fun agir(): String
}

/**
 * Robô Marciano básico. Responde a comandos de texto.
 * A lógica é idêntica à do arquivo Marciano.kt fornecido no enunciado.
 */
open class Marciano {
    val pergunta = "Certamente"
    val grito = "Opa! Calma aí!"
    val pergunta_grito = "Relaxa, eu sei o que estou fazendo!"
    val eu = "A responsabilidade é sua"
    val vazio = "Não me incomode"
    val outro = "Tudo bem, como quiser"

    open fun responda(comando: String): String {
        comando.run {
            return when {
                isNullOrBlank() -> vazio
                contains("eu").or(contains("Eu").or(contains("EU"))) -> eu
                contains("?").and(split(" ").any { it.uppercase().equals(it) }) -> pergunta_grito
                split(" ").any { it.uppercase().equals(it) } -> grito
                contains("?") -> pergunta
                else -> outro
            }
        }
    }
}

/**
 * Robô Marciano avançado. Além dos comandos de texto, faz operações matemáticas.
 */
open class MarcianoAvancado : Marciano() {
    open fun responda(comando: String, oper1: Double? = null, oper2: Double? = null): String {
        if (oper1 != null && oper2 != null) {
            val res = when (comando) {
                "some" -> oper1 + oper2
                "subtraia" -> oper1 - oper2
                "multiplique" -> oper1 * oper2
                "divida" -> oper1 / oper2
                else -> "Ou não"
            }
            return "Essa eu sei. $res"
        } else return super.responda(comando)
    }
}

/**
 * Robô Marciano premium. Executa uma ação personalizada pelo comando "agir".
 */
open class MarcianoPremium(val acao: MarcianoInterface) : MarcianoAvancado() {
    override fun responda(comando: String): String {
        return if (comando.equals("agir")) {
            "É pra já!\n${acao.agir()}"
        } else super.responda(comando)
    }
}
