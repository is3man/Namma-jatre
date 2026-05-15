package com.example.nama_jatre.ui.stories

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nama_jatre.databinding.FragmentStoriesBinding
import com.example.nama_jatre.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class StoriesFragment : Fragment() {

    private var _binding: FragmentStoriesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: StoriesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = StoriesAdapter { story ->
            runCatching {
                findNavController().navigate(
                    StoriesFragmentDirections.actionStoriesFragmentToStoryDetailsFragment(story.id)
                )
            }
        }

        binding.rvStories.layoutManager = LinearLayoutManager(requireContext())
        binding.rvStories.adapter = adapter

        binding.progressBar.visibility = View.VISIBLE
        viewModel.stories.observe(viewLifecycleOwner) { stories ->
            if (!isAdded) return@observe
            binding.progressBar.visibility = View.GONE
            binding.emptyState.visibility = if (stories.isEmpty()) View.VISIBLE else View.GONE
            binding.rvStories.visibility = if (stories.isEmpty()) View.GONE else View.VISIBLE
            adapter.submitList(stories)
        }
        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (isAdded) Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
        }

        if (viewModel.stories.value == null) {
            viewModel.fetchStories()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "StoriesFragment"
    }
}
