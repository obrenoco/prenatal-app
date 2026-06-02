package com.prenatal.app.ui.cadastro

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.prenatal.app.databinding.FragmentCadastroBinding
import com.prenatal.app.model.Gestante
import com.prenatal.app.viewmodel.GestanteViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class CadastroFragment : Fragment() {

    private var _binding: FragmentCadastroBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GestanteViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCadastroBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val hoje = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        binding.editUltimaConsulta.setText(hoje)

        binding.toolbarCadastro.setNavigationOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnSalvar.setOnClickListener {
            salvarGestante()
        }
    }

    private fun salvarGestante() {
        val nome = binding.editNome.text.toString().trim()
        val idadeStr = binding.editIdade.text.toString().trim()
        val semanaStr = binding.editSemana.text.toString().trim()

        if (nome.isBlank()) {
            binding.editNome.error = "Informe o nome"
            return
        }
        if (idadeStr.isBlank()) {
            binding.editIdade.error = "Informe a idade"
            return
        }
        if (semanaStr.isBlank()) {
            binding.editSemana.error = "Informe a semana gestacional"
            return
        }

        val gestante = Gestante(
            nome = nome,
            idade = idadeStr.toIntOrNull() ?: 0,
            contato = binding.editContato.text.toString().trim(),
            semanaGestacional = semanaStr.toIntOrNull() ?: 0,
            tipoSanguineo = binding.spinnerTipoSanguineo.selectedItem.toString(),
            dataUltimaConsulta = binding.editUltimaConsulta.text.toString().trim(),
            dataProximoRetorno = binding.editProximoRetorno.text.toString().trim(),
            observacoes = binding.editObservacoes.text.toString().trim()
        )

        viewModel.salvar(gestante)
        Toast.makeText(requireContext(), "Paciente salva com sucesso!", Toast.LENGTH_SHORT).show()
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
