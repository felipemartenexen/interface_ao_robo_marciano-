package com.mapiaeng.marciano

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mapiaeng.marciano.model.ComandoHistorico
import com.mapiaeng.marciano.model.MarcianoPremium

/**
 * ViewModel compartilhado por todos os Fragments (escopo da Activity).
 * Mantém a instância única do robô e o histórico de comandos, sobrevivendo
 * a mudanças de configuração (ex.: rotação de tela).
 */
class MarcianoViewModel : ViewModel() {

    // Ações que o robô executa quando recebe o comando "agir".
    private val acoes = listOf(
        "Estendo meus três tentáculos e aceno para você. 👽",
        "Ligo os motores da nave e dou uma volta rápida por Marte.",
        "Pisco meus dois olhos verdes em sinal de concordância.",
        "Ajusto minha antena e capto uma transmissão da Terra."
    )

    // MarcianoPremium recebe a ação personalizada via lambda (conversão SAM).
    private val robo = MarcianoPremium { acoes.random() }

    private val _historico = MutableLiveData<List<ComandoHistorico>>(emptyList())
    val historico: LiveData<List<ComandoHistorico>> = _historico

    /** Envia um comando de texto ao robô e registra no histórico. */
    fun responder(comando: String): String {
        registrar(ComandoHistorico.Texto(comando))
        return robo.responda(comando)
    }

    /** Envia uma operação matemática ao robô e registra no histórico. */
    fun responderOperacao(operacao: String, oper1: Double, oper2: Double): String {
        registrar(ComandoHistorico.Operacao(operacao, oper1, oper2))
        return robo.responda(operacao, oper1, oper2)
    }

    private fun registrar(comando: ComandoHistorico) {
        _historico.value = (_historico.value ?: emptyList()) + comando
    }
}
