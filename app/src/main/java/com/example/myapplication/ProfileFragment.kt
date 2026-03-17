package com.example.myapplication.

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.FragmentProfileBinding


class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUserProfile()
        setupMenuClickListeners()
    }

    private fun setupUserProfile() {
        binding.apply {
            // These IDs must exist in your XML for the profile header
            // Example: android:id="@+id/tvUserName"
            val tvUserName = null
            tvUserName. = "User"
            mail.text = "User@email.com"

            // The blue '+' button logic
            val btnEditProfileImage = null
            btnEditProfileImage.setOnClickListener {
                showToast("Change Profile Photo")
            }
        }
    }

    private fun setupMenuClickListeners() {
        binding.apply {
            cardorderhistory.setOnClickListener { navigateTo("Order History") }
            cardsaveditems.setOnClickListener { navigateTo("Saved Items") }
            cardaddresses.setOnClickListener { navigateTo("Addresses") }
            cardpaymentmethods.setOnClickListener { navigateTo("Payment Methods") }
            cardsettings.setOnClickListener { navigateTo("Settings") }
           cardhelpsupport.setOnClickListener { navigateTo("Help & Support") }
        }
    }

    private fun navigateTo(destination: String) {
        showToast("Opening $destination")
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}