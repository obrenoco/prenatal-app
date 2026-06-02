package com.prenatal.app.ui.detalhe

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.prenatal.app.R
import com.prenatal.app.databinding.FragmentDetalheBinding
import com.prenatal.app.model.Gestante
import com.prenatal.app.viewmodel.GestanteViewModel

class DetalheFragment : Fragment() {

    private var _binding: FragmentDetalheBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GestanteViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalheBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.gestanteSelecionada.observe(viewLifecycleOwner) { gestante ->
            gestante?.let { popular(it) }
        }

        binding.toolbarDetalhe.setNavigationOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnRegistrarConsulta.setOnClickListener {
            findNavController().navigate(R.id.action_detalhe_to_consulta)
        }

        binding.btnExcluir.setOnClickListener {
            viewModel.gestanteSelecionada.value?.let { g ->
                viewModel.excluir(g.id)
                findNavController().popBackStack()
            }
        }
    }

    private fun popular(g: Gestante) {
        val iniciais = g.nome.split(" ").take(2).joinToString("") { it.first().uppercase() }
        binding.textIniciais.text = iniciais
        binding.textNomeDetalhe.text = g.nome
        binding.textSubDetalhe.text = "${g.idade} anos"
        binding.chipSemana.text = "${g.semanaGestacional} semanas"
        binding.chipTipoSanguineo.text = g.tipoSanguineo.ifBlank { "—" }
        binding.textUltimaConsulta.text = g.dataUltimaConsulta.ifBlank { "—" }
        binding.textProximoRetorno.text = g.dataProximoRetorno.ifBlank { "—" }
        binding.textTotalConsultas.text = g.historicoConsultas.size.toString()
        binding.textObservacoes.text = g.observacoes.ifBlank { "Nenhuma observação registrada." }
        binding.textContato.text = g.contato.ifBlank { "—" }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
