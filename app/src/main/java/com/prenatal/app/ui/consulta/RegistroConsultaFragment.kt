package com.prenatal.app.ui.consulta

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.prenatal.app.databinding.FragmentRegistroConsultaBinding
import com.prenatal.app.model.Consulta
import com.prenatal.app.viewmodel.GestanteViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class RegistroConsultaFragment : Fragment() {

    private var _binding: FragmentRegistroConsultaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GestanteViewModel by activityViewModels()
    private var semanaAtual = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegistroConsultaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val gestante = viewModel.gestanteSelecionada.value
        semanaAtual = gestante?.semanaGestacional ?: 0

        binding.textSemanaAtual.text = semanaAtual.toString()

        val hoje = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        binding.editDataConsulta.setText(hoje)
        binding.textNomePaciente.text = gestante?.nome ?: ""

        binding.btnMenosSemana.setOnClickListener {
            if (semanaAtual > 1) {
                semanaAtual--
                binding.textSemanaAtual.text = semanaAtual.toString()
            }
        }

        binding.btnMaisSemana.setOnClickListener {
            if (semanaAtual < 42) {
                semanaAtual++
                binding.textSemanaAtual.text = semanaAtual.toString()
            }
        }

        binding.toolbarConsulta.setNavigationOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnSalvarConsulta.setOnClickListener {
            salvarConsulta()
        }

        popularHistorico(gestante?.historicoConsultas?.take(3)
            ?.joinToString("\n\n") { c ->
                "• ${c.data} — ${c.semana} sem.\n  ${c.observacoes.take(60)}"
            } ?: "Nenhuma consulta anterior."
        )
    }

    private fun popularHistorico(texto: String) {
        binding.textHistorico.text = texto
    }

    private fun salvarConsulta() {
        val proximoRetorno = binding.editProximoRetorno.text.toString().trim()
        val obs = binding.editObservacoesConsulta.text.toString().trim()
        val dataConsulta = binding.editDataConsulta.text.toString().trim()

        if (proximoRetorno.isBlank()) {
            binding.editProximoRetorno.error = "Informe a data do próximo retorno"
            return
        }

        val consulta = Consulta(
            data = dataConsulta,
            semana = semanaAtual,
            proximoRetorno = proximoRetorno,
            observacoes = obs
        )

        val gestanteId = viewModel.gestanteSelecionada.value?.id ?: return
        viewModel.registrarConsulta(gestanteId, consulta)

        Toast.makeText(requireContext(), "Consulta registrada!", Toast.LENGTH_SHORT).show()
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
