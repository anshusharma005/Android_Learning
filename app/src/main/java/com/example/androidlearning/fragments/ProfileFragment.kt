package com.example.androidlearning.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.androidlearning.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var binding: FragmentProfileBinding? = null
    private val args: ProfileFragmentArgs by navArgs()

    private var backPressTime: Long = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner) {
            if (System.currentTimeMillis() - backPressTime < 2000) {
                findNavController().popBackStack()
            } else {
                backPressTime = System.currentTimeMillis()

                Toast.makeText(requireContext(), "Press one more time to pop", Toast.LENGTH_SHORT).show()
            }
        }
        binding?.userName?.text = args.userName
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}