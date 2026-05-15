package com.example.nama_jatre.ui.schedule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.navArgs
import com.example.nama_jatre.R
import com.example.nama_jatre.databinding.FragmentEventDetailsBinding
import com.example.nama_jatre.viewmodel.MainViewModel

class EventDetailsFragment : Fragment() {

    private var _binding: FragmentEventDetailsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private val args: EventDetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val eventId = args.eventId
        val event = viewModel.events.value?.find { it.id == eventId }

        if (event == null) {
            binding.tvEventName.text = getString(R.string.event_not_found)
            binding.tvDescription.text = getString(R.string.event_not_found)
            binding.tvTime.visibility = View.GONE
            binding.tvLocation.visibility = View.GONE
            return
        }

        event.let {
            binding.tvEventName.text = it.name
            binding.tvTime.text = it.time
            binding.tvLocation.text = it.location
            binding.tvDescription.text = it.description
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "EventDetailsFragment"
    }
}
