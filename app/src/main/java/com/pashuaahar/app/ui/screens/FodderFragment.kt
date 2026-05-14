package com.pashuaahar.app.ui.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.pashuaahar.app.data.repository.FodderRepository
import com.pashuaahar.app.databinding.FragmentFodderBinding
import com.pashuaahar.app.ui.adapters.FodderAdapter

class FodderFragment : Fragment() {

    private var _binding: FragmentFodderBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFodderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvFodder.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvFodder.adapter = FodderAdapter(FodderRepository.fodderList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
