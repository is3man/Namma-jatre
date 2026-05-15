package com.example.nama_jatre.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nama_jatre.R
import com.example.nama_jatre.databinding.FragmentHomeBinding
import com.example.nama_jatre.ui.lostfound.LostFoundAdapter
import com.example.nama_jatre.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var lostAdapter: LostFoundAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardSchedule.setOnClickListener {
            runCatching { findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToScheduleFragment()) }
        }
        binding.cardLostFound.setOnClickListener {
            runCatching { findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToLostFoundFragment()) }
        }
        binding.cardParking.setOnClickListener {
            runCatching { findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToParkingMapFragment()) }
        }
        binding.cardStories.setOnClickListener {
            runCatching { findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToStoriesFragment()) }
        }

        // Setup Recent Lost & Found
        lostAdapter = LostFoundAdapter()
        binding.rvRecentLost.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRecentLost.adapter = lostAdapter

        viewModel.events.observe(viewLifecycleOwner) { events ->
            if (!isAdded) return@observe
            val ongoingEvent = events.find { it.status == "Ongoing" }
            val nextUpcoming = events.find { it.status == "Upcoming" }
            val displayEvent = ongoingEvent ?: nextUpcoming
            
            if (displayEvent != null) {
                binding.tvHighlightTitle.text = displayEvent.name
                binding.tvHighlightTimeLoc.text = "${displayEvent.time} • ${displayEvent.location}"
                binding.tvHighlightDesc.text = displayEvent.description
                binding.tvHighlightStatus.text = displayEvent.status
                binding.tvHighlightStatus.visibility = View.VISIBLE
                
                binding.cardHighlight.setOnClickListener {
                    runCatching { 
                        findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToScheduleFragment()) 
                    }
                }
            } else {
                binding.tvHighlightTitle.text = getString(R.string.no_highlight)
                binding.tvHighlightTimeLoc.text = ""
                binding.tvHighlightDesc.text = ""
                binding.tvHighlightStatus.visibility = View.GONE
            }
        }
        viewModel.lostItems.observe(viewLifecycleOwner) { items ->
            if (!isAdded) return@observe
            // Show only the 3 most recent items on home screen
            lostAdapter.submitList(items.take(3))
        }

        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (isAdded) Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
        }
        
        if (viewModel.events.value == null) {
            viewModel.fetchEvents()
        }
        if (viewModel.lostItems.value == null) {
            viewModel.fetchLostItems()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "HomeFragment"
    }
}
