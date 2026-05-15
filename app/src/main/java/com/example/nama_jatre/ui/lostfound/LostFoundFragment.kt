package com.example.nama_jatre.ui.lostfound

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nama_jatre.databinding.FragmentLostFoundBinding
import com.example.nama_jatre.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class LostFoundFragment : Fragment() {

    private var _binding: FragmentLostFoundBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: LostFoundAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLostFoundBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = LostFoundAdapter()
        binding.rvLostFound.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLostFound.adapter = adapter

        binding.fabReport.setOnClickListener {
            runCatching<Unit> {
                findNavController().navigate(LostFoundFragmentDirections.actionLostFoundFragmentToReportItemFragment())
            }
        }

        binding.progressBar.visibility = View.VISIBLE
        viewModel.lostItems.observe(viewLifecycleOwner) { items ->
            if (!isAdded) return@observe
            binding.progressBar.visibility = View.GONE
            binding.emptyState.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
            binding.rvLostFound.visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
            adapter.submitList(items)
        }
        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (isAdded) {
                binding.progressBar.visibility = View.GONE
                Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
            }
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
        private const val TAG = "LostFoundFragment"
    }
}
