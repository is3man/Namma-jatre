package com.example.nama_jatre.ui.schedule

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.Event
import com.example.nama_jatre.databinding.ItemEventBinding

class ScheduleAdapter(private val onEventClick: (Event) -> Unit) : RecyclerView.Adapter<ScheduleAdapter.EventViewHolder>() {

    private var events = listOf<Event>()

    fun submitList(list: List<Event>) {
        events = list
        notifyDataSetChanged()
    }

    inner class EventViewHolder(private val binding: ItemEventBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(event: Event) {
            binding.tvEventName.text = event.name
            binding.tvTime.text = event.time
            binding.tvLocation.text = event.location
            binding.tvStatus.text = event.status
            
            val context = binding.root.context
            val (stripeColor, statusColor) = when (event.status) {
                "Ongoing" -> context.getColor(R.color.festival_leaf) to context.getColor(R.color.festival_leaf)
                "Completed" -> context.getColor(R.color.text_light) to context.getColor(R.color.text_light)
                else -> context.getColor(R.color.festival_marigold) to context.getColor(R.color.festival_marigold_dark)
            }
            
            binding.accentStripe.setBackgroundColor(stripeColor)
            binding.tvStatus.setTextColor(statusColor)

            binding.root.setOnClickListener {
                onEventClick(event)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(events[position])
    }

    override fun getItemCount(): Int = events.size
}
