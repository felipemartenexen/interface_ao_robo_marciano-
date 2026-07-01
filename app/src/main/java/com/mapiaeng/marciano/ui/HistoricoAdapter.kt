package com.mapiaeng.marciano.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mapiaeng.marciano.databinding.ItemHistoricoBinding
import com.mapiaeng.marciano.model.ComandoHistorico

/**
 * Adapter da lista de histórico. Cada item é clicável e reenvia o comando ao robô.
 */
class HistoricoAdapter(
    private val onItemClick: (ComandoHistorico) -> Unit
) : ListAdapter<ComandoHistorico, HistoricoAdapter.ViewHolder>(DIFF) {

    inner class ViewHolder(private val binding: ItemHistoricoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ComandoHistorico) {
            binding.textComando.text = item.descricao
            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoricoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<ComandoHistorico>() {
            override fun areItemsTheSame(a: ComandoHistorico, b: ComandoHistorico) = a === b
            override fun areContentsTheSame(a: ComandoHistorico, b: ComandoHistorico) = a == b
        }
    }
}
