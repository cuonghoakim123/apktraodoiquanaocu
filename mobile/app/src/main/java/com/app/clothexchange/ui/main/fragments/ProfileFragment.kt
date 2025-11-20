package com.app.clothexchange.ui.main.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.app.clothexchange.databinding.FragmentProfileBinding
import com.app.clothexchange.ui.auth.LoginActivity
import com.app.clothexchange.ui.profile.EditProfileActivity
import com.app.clothexchange.ui.order.OrderActivity
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.loadImage
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.AuthViewModel

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: AuthViewModel by viewModels()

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
        
        setupObservers()
        setupListeners()
        
        viewModel.getProfile()
    }

    override fun onResume() {
        super.onResume()
        // Refresh profile when returning from edit
        viewModel.getProfile()
    }

    private fun setupObservers() {
        viewModel.profileResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    resource.data?.let { user ->
                        binding.tvUserName.text = user.full_name
                        
                        // Email
                        if (!user.email.isNullOrEmpty()) {
                            binding.tvEmail.text = user.email
                            binding.layoutEmail.visibility = View.VISIBLE
                        } else {
                            binding.layoutEmail.visibility = View.GONE
                        }
                        
                        // Phone
                        if (!user.phone.isNullOrEmpty()) {
                            binding.tvPhone.text = user.phone
                            binding.layoutPhone.visibility = View.VISIBLE
                        } else {
                            binding.layoutPhone.visibility = View.GONE
                        }
                        
                        // Address
                        if (!user.address.isNullOrEmpty()) {
                            binding.tvAddress.text = user.address
                            binding.layoutAddress.visibility = View.VISIBLE
                        } else {
                            binding.layoutAddress.visibility = View.GONE
                        }
                        
                        // Bio
                        binding.tvBio.text = user.bio ?: "Chưa có giới thiệu"
                        
                        // Verified badge
                        binding.layoutVerified.visibility = if (user.is_verified) View.VISIBLE else View.GONE
                        
                        // Avatar
                        binding.ivAvatar.loadImage(user.avatar_url)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    requireContext().showToast(resource.message ?: "Lỗi tải profile")
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnEditProfile.setOnClickListener {
            val intent = Intent(requireContext(), EditProfileActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnEditAvatar.setOnClickListener {
            val intent = Intent(requireContext(), EditProfileActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnMyProducts.setOnClickListener {
            val intent = Intent(requireContext(), com.app.clothexchange.ui.product.MyProductsActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnOrders.setOnClickListener {
            val intent = Intent(requireContext(), OrderActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}




