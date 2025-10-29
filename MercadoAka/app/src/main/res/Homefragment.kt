package com.example.mercadofacil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val botaoDetalhes = view.findViewById<Button>(R.id.btnProduto)
        botaoDetalhes.setOnClickListener {
            val action = HomeFragmentDirections
                .actionHomeFragmentToDetalheFragment("Arroz Branco 5kg")
            findNavController().navigate(action)
        }

        return view
    }
}
