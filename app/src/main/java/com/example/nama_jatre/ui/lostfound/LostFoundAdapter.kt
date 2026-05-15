package com.example.nama_jatre.ui.lostfound

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.LostItem
import com.example.nama_jatre.databinding.ItemLostFoundBinding

class LostFoundAdapter : RecyclerView.Adapter<LostFoundAdapter.LostFoundViewHolder>() {

    private var items = listOf<LostItem>()

    fun submitList(list: List<LostItem>) {
        items = list
        notifyDataSetChanged()
    }

    inner class LostFoundViewHolder(private val binding: ItemLostFoundBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: LostItem) {
            binding.tvItemName.text = item.name
            binding.tvDescription.text = item.description
            binding.tvStatus.text = item.status

            if (item.imageUrl.isNotEmpty()) {
                Glide.with(binding.ivItemImage.context)
                    .load(item.imageUrl)
                    .placeholder(R.drawable.ic_image_placeholder)
                    .error(R.drawable.ic_image_placeholder)
                    .centerCrop()
                    .into(binding.ivItemImage)
            } else {
                binding.ivItemImage.setImageResource(R.drawable.ic_image_placeholder)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LostFoundViewHolder {
        val binding = ItemLostFoundBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LostFoundViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LostFoundViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
