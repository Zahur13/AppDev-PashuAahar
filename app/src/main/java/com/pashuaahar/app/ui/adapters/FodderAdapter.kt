package com.pashuaahar.app.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pashuaahar.app.data.models.Fodder
import com.pashuaahar.app.databinding.ItemFodderBinding
import com.pashuaahar.app.utils.IconHelper

class FodderAdapter(private val items: List<Fodder>) :
    RecyclerView.Adapter<FodderAdapter.VH>() {

    inner class VH(val binding: ItemFodderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemFodderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val ctx = holder.binding.root.context
        holder.binding.ivIcon.setImageResource(IconHelper.getDrawableId(ctx, item.iconRes))
        holder.binding.tvName.text = item.name
        holder.binding.tvHindi.text = item.nameHindi
        holder.binding.tvProtein.text = String.format("Protein: %.1f%%", item.proteinPercent)
        holder.binding.tvEnergy.text = String.format("Energy: %.1f MJ/kg", item.energyMJ)
        holder.binding.tvPrice.text = String.format("₹ %.0f / kg", item.pricePerKg)
    }

    override fun getItemCount(): Int = items.size
}
