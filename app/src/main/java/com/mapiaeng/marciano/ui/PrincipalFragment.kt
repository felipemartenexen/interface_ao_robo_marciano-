package com.mapiaeng.marciano.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.mapiaeng.marciano.R
import com.mapiaeng.marciano.databinding.FragmentPrincipalBinding

/**
 * Tela principal: entrada da mensagem (EditText) e botão para enviar ao robô.
 * O campo é sempre limpo quando esta tela volta a aparecer (requisito do enunciado).
 */
class PrincipalFragment : Fragment() {

    private var _binding: FragmentPrincipalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrincipalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Envia a mensagem digitada para a tela de resposta.
        binding.btnEnviar.setOnClickListener {
            val mensagem = binding.editMensagem.text?.toString().orEmpty()
            val bundle = bundleOf(
                "comando" to mensagem,
                "operacao" to false
            )
            findNavController().navigate(R.id.action_principal_to_resposta, bundle)
        }

        // Extra: tela intermediária de operações matemáticas.
        binding.btnOperacoes.setOnClickListener {
            findNavController().navigate(R.id.action_principal_to_operacao)
        }

        // Extra: tela de histórico de comandos.
        binding.btnHistorico.setOnClickListener {
            findNavController().navigate(R.id.action_principal_to_historico)
        }
    }

    override fun onResume() {
        super.onResume()
        // Requisito: ao retornar à tela principal, o campo deve estar limpo.
        binding.editMensagem.text?.clear()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
