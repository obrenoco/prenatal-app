package com.prenatal.app.ui.lista

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.prenatal.app.databinding.ItemGestanteBinding
import com.prenatal.app.model.Gestante
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class GestanteAdapter(
    private val onClick: (Gestante) -> Unit
) : ListAdapter<Gestante, GestanteAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemGestanteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(gestante: Gestante) {
            val iniciais = gestante.nome.split(" ")
                .take(2).joinToString("") { it.first().uppercase() }

            binding.textIniciais.text = iniciais
            binding.textNome.text = gestante.nome
            binding.textMeta.text = "${gestante.idade} anos"
            binding.textSemana.text = "${gestante.semanaGestacional} sem"
            binding.textRetorno.text = formatarRetorno(gestante.dataProximoRetorno)

            val urgente = isRetornoHoje(gestante.dataProximoRetorno)
            binding.root.setBackgroundResource(
                if (urgente) com.prenatal.app.R.drawable.bg_card_urgente
                else com.prenatal.app.R.drawable.bg_card_normal
            )

            binding.root.setOnClickListener { onClick(gestante) }
        }

        private fun formatarRetorno(data: String): String {
            if (data.isBlank()) return "—"
            return try {
                val fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy")
                val d = LocalDate.parse(data, fmt)
                val hoje = LocalDate.now()
                when {
                    d.isEqual(hoje) -> "Hoje"
                    d.isEqual(hoje.plusDays(1)) -> "Amanhã"
                    d.isBefore(hoje) -> "Atrasado"
                    else -> data
                }
            } catch (e: Exception) { data }
        }

        private fun isRetornoHoje(data: String): Boolean {
            return try {
                val fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy")
                LocalDate.parse(data, fmt).isEqual(LocalDate.now())
            } catch (e: Exception) { false }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemGestanteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Gestante>() {
        override fun areItemsTheSame(a: Gestante, b: Gestante) = a.id == b.id
        override fun areContentsTheSame(a: Gestante, b: Gestante) = a == b
    }
}
