package com.example.navapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.navapp.databinding.FragmentFirstBinding


class FirstFragment : Fragment() {
private  lateinit var binding: FragmentFirstBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }







    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvName.setOnClickListener {
            // Считываем текст **в момент нажатия**
            val number = binding.etEditText.text.toString()
            if (number.isNotEmpty()) { // проверяем, что текст не пустой
                val action = FirstFragmentDirections.actionFirstFragmentToSecondFragment(number)
                findNavController().navigate(action)
            }
        }
    }




}




