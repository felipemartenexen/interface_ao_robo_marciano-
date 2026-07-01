package com.mapiaeng.marciano.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.mapiaeng.marciano.R
import com.mapiaeng.marciano.databinding.FragmentOperacaoBinding

/**
 * Tela intermediária (extra): permite escolher a operação e digitar os dois valores.
 * Ao calcular, navega para a tela de resposta enviando a operação matemática ao robô.
 */
class OperacaoFragment : Fragment() {

    private var _binding: FragmentOperacaoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOperacaoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCalcular.setOnClickListener {
            val op1 = binding.editOperando1.text?.toString()?.toDoubleOrNull()
            val op2 = binding.editOperando2.text?.toString()?.toDoubleOrNull()

            if (op1 == null || op2 == null) {
                Toast.makeText(requireContext(), R.string.erro_valores, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val operacao = when (binding.radioOperacoes.checkedRadioButtonId) {
                R.id.radioSomar -> "some"
                R.id.radioSubtrair -> "subtraia"
                R.id.radioMultiplicar -> "multiplique"
                R.id.radioDividir -> "divida"
                else -> "some"
            }

            val bundle = bundleOf(
                "comando" to operacao,
                "operacao" to true,
                "operando1" to op1.toFloat(),
                "operando2" to op2.toFloat()
            )
            findNavController().navigate(R.id.action_operacao_to_resposta, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
