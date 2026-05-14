package com.pashuaahar.app.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pashuaahar.app.data.models.RecipeItem
import com.pashuaahar.app.databinding.ItemRecipeBinding
import com.pashuaahar.app.utils.IconHelper

class RecipeAdapter(private val items: List<RecipeItem>) :
    RecyclerView.Adapter<RecipeAdapter.VH>() {

    inner class VH(val binding: ItemRecipeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemRecipeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val ctx = holder.binding.root.context
        holder.binding.ivFodder.setImageResource(IconHelper.getDrawableId(ctx, item.fodder.iconRes))
        holder.binding.tvName.text = "${item.fodder.name} (${item.fodder.nameHindi})"
        holder.binding.tvQty.text = String.format("%.2f kg", item.quantityKg)
        holder.binding.tvCost.text = String.format("₹ %.1f", item.cost)
    }

    override fun getItemCount(): Int = items.size
}
