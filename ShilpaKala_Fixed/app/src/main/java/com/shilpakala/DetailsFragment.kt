package com.shilpakala

import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.shilpakala.databinding.FragmentDetailsBinding

class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private var selectedWood = "Ivory Wood"
    private var photoPath: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        photoPath = arguments?.getString("photoPath") ?: ""

        // Show thumbnail of captured photo
        if (photoPath.isNotEmpty()) {
            val bitmap = BitmapFactory.decodeFile(photoPath)
            if (bitmap != null) {
                binding.ivPhotoThumb.setImageBitmap(bitmap)
            } else {
                binding.ivPhotoThumb.setBackgroundColor(android.graphics.Color.LTGRAY)
            }
        }

        // Wood type chip selection
        val chips = listOf(
            binding.chipIvory to "Ivory Wood",
            binding.chipRosewood to "Rosewood",
            binding.chipTeak to "Teak",
            binding.chipSandalwood to "Sandalwood"
        )

        chips.forEach { (chip, wood) ->
            chip.setOnClickListener {
                chips.forEach { (c, _) -> c.isChecked = false }
                chip.isChecked = true
                selectedWood = wood
            }
        }
        binding.chipIvory.isChecked = true

        binding.btnGeneratePhoto.setOnClickListener {
            val artisanName = binding.etArtisanName.text.toString().trim()
            val productName = binding.etProductName.text.toString().trim()
            val price = binding.etPrice.text.toString().trim()

            // Validation
            if (artisanName.isEmpty()) {
                binding.etArtisanName.error = "Please enter your name"
                binding.etArtisanName.requestFocus()
                return@setOnClickListener
            }
            if (productName.isEmpty()) {
                binding.etProductName.error = "Please enter product name"
                binding.etProductName.requestFocus()
                return@setOnClickListener
            }
            if (price.isEmpty()) {
                binding.etPrice.error = "Please enter price"
                binding.etPrice.requestFocus()
                return@setOnClickListener
            }
            if (photoPath.isEmpty()) {
                Toast.makeText(requireContext(), "No photo found. Please go back and take a photo.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            binding.btnGeneratePhoto.isEnabled = false
            binding.btnGeneratePhoto.text = "Generating..."

            val bundle = Bundle().apply {
                putString("photoPath", photoPath)
                putString("artisanName", artisanName)
                putString("productName", productName)
                putString("woodType", selectedWood)
                putString("price", price)
            }
            findNavController().navigate(R.id.action_details_to_preview, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
