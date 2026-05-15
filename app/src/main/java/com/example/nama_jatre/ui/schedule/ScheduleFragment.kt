package com.example.nama_jatre.ui.schedule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nama_jatre.databinding.FragmentScheduleBinding
import com.example.nama_jatre.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class ScheduleFragment : Fragment() {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: ScheduleAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScheduleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ScheduleAdapter { event ->
            runCatching {
                findNavController().navigate(
                    ScheduleFragmentDirections.actionScheduleFragmentToEventDetailsFragment(event.id)
                )
            }.onFailure {
                if (isAdded) Snackbar.make(binding.root, it.message.orEmpty(), Snackbar.LENGTH_SHORT).show()
            }
        }

        binding.rvSchedule.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSchedule.adapter = adapter

        binding.progressBar.visibility = View.VISIBLE
        viewModel.events.observe(viewLifecycleOwner) { events ->
            if (!isAdded) return@observe
            binding.progressBar.visibility = View.GONE
            binding.emptyState.visibility = if (events.isEmpty()) View.VISIBLE else View.GONE
            binding.rvSchedule.visibility = if (events.isEmpty()) View.GONE else View.VISIBLE
            adapter.submitList(events)
        }
        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (isAdded) {
                binding.progressBar.visibility = View.GONE
                Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
            }
        }

        if (viewModel.events.value == null) {
            viewModel.fetchEvents()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "ScheduleFragment"
    }
}
