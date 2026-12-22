package com.example.androidlearning.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.androidlearning.broadcast_receiver.CustomBroadcastReceiver
import com.example.androidlearning.databinding.FragmentMainBinding
import com.example.androidlearning.services.MyBoundForegroundService
import com.example.androidlearning.utils.Constants

private const val TAG = "AndroidLearningAppLifecycle"

class MainFragment : Fragment() {
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d(TAG, "Main_Fragment: onAttach")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "Main_Fragment: OnCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "Main_Fragment: onCreateView")
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "Main_Fragment: onViewCreated")
        binding?.title?.text = arguments?.getString("GET_NAME") ?: "Hell"
        initClickListener()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "Main_Fragment: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "Main_Fragment: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "Main_Fragment: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "Main_Fragment: onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "Main_Fragment: onDestroyView")
        _binding = null
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Main_Fragment: onDestroy")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d(TAG, "Main_Fragment: onDetach")
    }

    private fun initClickListener() {
        binding?.apply {
            changeFragment.setOnClickListener {
//                findNavController().navigate(R.id.action_mainFragment_to_profileFragment)
                findNavController().navigate(
                    MainFragmentDirections.actionMainFragmentToProfileFragment(
                        userName = "Anshu"
                    )
                )
            }

            sendCustomBroadcast.setOnClickListener {
                activity?.stopService(Intent(activity, MyBoundForegroundService::class.java))

                // Explicit Broadcast Receiver
                val intent = Intent(requireContext(), CustomBroadcastReceiver::class.java).apply {
                    action = Constants.CUSTOM_BROADCAST_EVENT
                    putExtra(Constants.CUSTOM_BROADCAST_EXTRA_MESSAGE, "Hello Explicit Broadcast!")
                }
                activity?.sendBroadcast(intent)
            }
        }
    }
}