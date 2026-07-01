package com.mapiaeng.marciano.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.mapiaeng.marciano.MarcianoViewModel
import com.mapiaeng.marciano.R
import com.mapiaeng.marciano.databinding.FragmentHistoricoBinding
import com.mapiaeng.marciano.model.ComandoHistorico

/**
 * Tela de histórico (extra): lista os comandos já enviados ao robô.
 * Ao tocar em um item, o mesmo comando é reenviado ao robô.
 */
class HistoricoFragment : Fragment() {

    private var _binding: FragmentHistoricoBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MarcianoViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoricoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = HistoricoAdapter { comando -> reenviar(comando) }

        binding.recyclerHistorico.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerHistorico.adapter = adapter
        binding.recyclerHistorico.addItemDecoration(
            DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL)
        )

        viewModel.historico.observe(viewLifecycleOwner) { lista ->
            // Mostra os mais recentes primeiro.
            adapter.submitList(lista.reversed())
            binding.textVazio.visibility = if (lista.isEmpty()) View.VISIBLE else View.GONE
            binding.textDica.visibility = if (lista.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    /** Reenvia o comando selecionado, reconstruindo o mesmo Bundle usado no envio original. */
    private fun reenviar(comando: ComandoHistorico) {
        val bundle = when (comando) {
            is ComandoHistorico.Texto -> bundleOf(
                "comando" to comando.comando,
                "operacao" to false
            )
            is ComandoHistorico.Operacao -> bundleOf(
                "comando" to comando.operacao,
                "operacao" to true,
                "operando1" to comando.operando1.toFloat(),
                "operando2" to comando.operando2.toFloat()
            )
        }
        findNavController().navigate(R.id.action_historico_to_resposta, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
