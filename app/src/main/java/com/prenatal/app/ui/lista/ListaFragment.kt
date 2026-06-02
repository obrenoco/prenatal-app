package com.prenatal.app.ui.lista

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.prenatal.app.R
import com.prenatal.app.databinding.FragmentListaBinding
import com.prenatal.app.viewmodel.GestanteViewModel

class ListaFragment : Fragment() {

    private var _binding: FragmentListaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GestanteViewModel by activityViewModels()
    private lateinit var adapter: GestanteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = GestanteAdapter { gestante ->
            viewModel.selecionar(gestante.id)
            findNavController().navigate(R.id.action_lista_to_detalhe)
        }

        binding.recyclerView.adapter = adapter

        viewModel.gestantes.observe(viewLifecycleOwner) { lista ->
            adapter.submitList(lista)
            binding.textTotalPacientes.text = "${lista.size} pacientes ativas"
            binding.emptyState.visibility = if (lista.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabNovaGestante.setOnClickListener {
            findNavController().navigate(R.id.action_lista_to_cadastro)
        }

        binding.editBusca.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val filtrada = viewModel.gestantes.value?.filter {
                    it.nome.lowercase().contains(query)
                } ?: emptyList()
                adapter.submitList(filtrada)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun onResume() {
        super.onResume()
        viewModel.carregarGestantes()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
