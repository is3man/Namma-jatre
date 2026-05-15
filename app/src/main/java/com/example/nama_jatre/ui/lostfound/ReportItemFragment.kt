package com.example.nama_jatre.ui.lostfound

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.LostItem
import com.example.nama_jatre.databinding.FragmentReportItemBinding
import com.example.nama_jatre.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class ReportItemFragment : Fragment() {

    private var _binding: FragmentReportItemBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private var selectedImageUri: Uri? = null
    private val imagePicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        selectedImageUri = uri
        _binding?.let {
            it.ivPreview.setImageURI(uri)
            it.ivPreview.visibility = if (uri == null) View.GONE else View.VISIBLE
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnPickImage.setOnClickListener {
            imagePicker.launch("image/*")
        }

        binding.btnSubmit.setOnClickListener {
            val name = binding.etItemName.text.toString()
            val desc = binding.etDescription.text.toString()
            val contact = binding.etContact.text.toString()

            if (name.isNotEmpty() && desc.isNotEmpty()) {
                binding.progressBar.visibility = View.VISIBLE
                val item = LostItem(
                    name = name,
                    description = desc,
                    contactInfo = contact
                )
                viewModel.reportLostItem(item, selectedImageUri, {
                    if (isAdded) {
                        binding.progressBar.visibility = View.GONE
                        Snackbar.make(binding.root, getString(R.string.reported_successfully), Snackbar.LENGTH_SHORT).show()
                        runCatching { findNavController().navigateUp() }
                    }
                }, { message ->
                    if (isAdded) {
                        binding.progressBar.visibility = View.GONE
                        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
                    }
                })
            } else {
                Snackbar.make(binding.root, getString(R.string.required_fields), Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "ReportItemFragment"
    }
}
