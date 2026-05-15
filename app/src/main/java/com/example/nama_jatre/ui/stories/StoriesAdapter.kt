package com.example.nama_jatre.ui.stories

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.Story
import com.example.nama_jatre.databinding.ItemStoryBinding

class StoriesAdapter(private val onStoryClick: (Story) -> Unit) : RecyclerView.Adapter<StoriesAdapter.StoryViewHolder>() {

    private var stories = listOf<Story>()

    fun submitList(list: List<Story>) {
        stories = list
        notifyDataSetChanged()
    }

    inner class StoryViewHolder(private val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(story: Story) {
            binding.tvStoryTitle.text = story.title
            binding.tvStoryCategory.text = story.category

            if (story.imageUrl.isNotEmpty()) {
                Glide.with(binding.ivStoryImage.context)
                    .load(story.imageUrl)
                    .placeholder(R.drawable.ic_image_placeholder)
                    .error(R.drawable.ic_image_placeholder)
                    .centerCrop()
                    .into(binding.ivStoryImage)
            } else {
                binding.ivStoryImage.setImageResource(R.drawable.ic_image_placeholder)
            }

            binding.root.setOnClickListener {
                onStoryClick(story)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind(stories[position])
    }

    override fun getItemCount(): Int = stories.size
}
