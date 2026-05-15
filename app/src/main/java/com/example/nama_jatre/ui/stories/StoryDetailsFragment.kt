package com.example.nama_jatre.ui.stories

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.nama_jatre.R
import com.example.nama_jatre.data.repository.GeminiProvider
import com.example.nama_jatre.databinding.FragmentStoryDetailsBinding
import com.example.nama_jatre.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class StoryDetailsFragment : Fragment() {

    private var _binding: FragmentStoryDetailsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private val args: StoryDetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStoryDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val storyId = args.storyId
        val story = viewModel.stories.value?.find { it.id == storyId }

        if (story == null) {
            binding.tvTitle.text = getString(R.string.story_not_found)
            binding.tvContent.text = getString(R.string.story_not_found)
            return
        }

        story.let {
            binding.tvTitle.text = it.title
            binding.tvCategory.text = it.category
            binding.tvContent.text = it.content

            if (it.imageUrl.isNotEmpty()) {
                Glide.with(requireContext())
                    .load(it.imageUrl)
                    .placeholder(R.drawable.ic_image_placeholder)
                    .error(R.drawable.ic_image_placeholder)
                    .centerCrop()
                    .into(binding.ivHeaderImage)
            } else {
                binding.ivHeaderImage.setImageResource(R.drawable.ic_image_placeholder)
            }

            // Fetch AI Insight
            lifecycleScope.launch {
                val insight = GeminiProvider.getFestivalInsight(it.title)
                if (insight != null && isAdded) {
                    binding.tvAIInsight.text = insight
                    binding.cardAIInsight.visibility = View.VISIBLE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "StoryDetailsFragment"
    }
}
