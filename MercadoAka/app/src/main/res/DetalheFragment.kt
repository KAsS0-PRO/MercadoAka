package com.example.mercadoAka

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs

class DetalheFragment : Fragment() {

    private val args: DetalheFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detalhe, container, false)
        val txtNomeProduto = view.findViewById<TextView>(R.id.txtNomeProduto)
        txtNomeProduto.text = "Produto: ${args.nomeProduto}"
        return view
    }
}
