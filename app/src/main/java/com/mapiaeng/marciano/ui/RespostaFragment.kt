package com.mapiaeng.marciano.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.mapiaeng.marciano.MarcianoViewModel
import com.mapiaeng.marciano.R
import com.mapiaeng.marciano.databinding.FragmentRespostaBinding

/**
 * Tela de resposta: envia a mensagem ao robô Marciano e mostra a resposta (TextView).
 * O botão "Voltar" e o botão voltar do Android retornam à tela principal.
 */
class RespostaFragment : Fragment() {

    private var _binding: FragmentRespostaBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MarcianoViewModel by activityViewModels()

    private var comandoTexto = ""
    private var respostaTexto = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRespostaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (savedInstanceState != null) {
            // Após rotação, recupera o estado sem reenviar (evita duplicar no histórico).
            comandoTexto = savedInstanceState.getString(KEY_COMANDO, "")
            respostaTexto = savedInstanceState.getString(KEY_RESPOSTA, "")
        } else {
            val args = requireArguments()
            val ehOperacao = args.getBoolean("operacao", false)
            if (ehOperacao) {
                val operacao = args.getString("comando", "")
                val op1 = args.getFloat("operando1", 0f).toDouble()
                val op2 = args.getFloat("operando2", 0f).toDouble()
                comandoTexto = descreverOperacao(operacao, op1, op2)
                respostaTexto = viewModel.responderOperacao(operacao, op1, op2)
            } else {
                val comando = args.getString("comando", "")
                comandoTexto = if (comando.isBlank()) "(mensagem vazia)" else comando
                respostaTexto = viewModel.responder(comando)
            }
        }

        binding.textComandoEnviado.text = getString(R.string.voce_disse, comandoTexto)
        binding.textResposta.text = respostaTexto

        binding.btnVoltar.setOnClickListener { voltarParaPrincipal() }
    }

    /** Retorna diretamente à tela principal, seja qual for o caminho percorrido. */
    private fun voltarParaPrincipal() {
        findNavController().popBackStack(R.id.principalFragment, false)
    }

    private fun descreverOperacao(operacao: String, op1: Double, op2: Double): String {
        val simbolo = when (operacao) {
            "some" -> "+"
            "subtraia" -> "-"
            "multiplique" -> "×"
            "divida" -> "÷"
            else -> "?"
        }
        return "$op1 $simbolo $op2"
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_COMANDO, comandoTexto)
        outState.putString(KEY_RESPOSTA, respostaTexto)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val KEY_COMANDO = "estado_comando"
        private const val KEY_RESPOSTA = "estado_resposta"
    }
}
