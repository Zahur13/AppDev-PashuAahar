package com.pashuaahar.app.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pashuaahar.app.data.models.VetTip
import com.pashuaahar.app.databinding.ItemTipBinding
import com.pashuaahar.app.utils.IconHelper

class TipsAdapter(
    private val items: List<VetTip>,
    private val onClick: (VetTip) -> Unit
) : RecyclerView.Adapter<TipsAdapter.VH>() {

    inner class VH(val binding: ItemTipBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemTipBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val tip = items[position]
        val ctx = holder.binding.root.context
        holder.binding.ivIcon.setImageResource(IconHelper.getDrawableId(ctx, tip.iconRes))
        holder.binding.tvTitle.text = tip.title
        holder.binding.tvDesc.text = tip.description
        holder.binding.tvCategory.text = tip.category
        holder.binding.root.setOnClickListener { onClick(tip) }
    }

    override fun getItemCount(): Int = items.size
}
