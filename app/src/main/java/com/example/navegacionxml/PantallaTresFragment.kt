package com.example.navegacionxml

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.navegacionxml.databinding.FragmentPantallaTresBinding

/** Pantalla 3: RECIBE la palabra y las letras, muestra un resumen y vuelve al inicio. */
class PantallaTresFragment : Fragment() {

    private var _binding: FragmentPantallaTresBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPantallaTresBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val argumentos = requireArguments()
        val palabra = argumentos.getString(Claves.PALABRA).orEmpty()
        val letras = argumentos.getInt(Claves.LETRAS) // un Int: getInt, no getString

        binding.textoResumen.text =
            getString(R.string.resumen, palabra, letras, palabra.reversed())

        binding.botonInicio.setOnClickListener {
            // La acción tiene popUpTo + inclusive (ver nav_graph.xml): limpia la pila
            // y deja una pantalla 1 nueva. No se envían argumentos.
            findNavController().navigate(R.id.action_tres_a_uno)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
