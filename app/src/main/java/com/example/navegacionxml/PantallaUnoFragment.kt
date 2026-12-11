package com.example.navegacionxml

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.navegacionxml.databinding.FragmentPantallaUnoBinding

/** Pantalla 1: pide una palabra y la ENVÍA a la pantalla 2 dentro de un Bundle. */
class PantallaUnoFragment : Fragment() {

    // ViewBinding: solo existe mientras la vista existe (entre onCreateView y onDestroyView).
    private var _binding: FragmentPantallaUnoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPantallaUnoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.botonSiguiente.setOnClickListener {
            val palabra = binding.campoPalabra.text.toString().trim()
            if (palabra.isEmpty()) {
                binding.campoPalabra.error = getString(R.string.error_vacio)
                return@setOnClickListener
            }

            // 1) Se arma el Bundle: un "paquete" de pares clave -> valor.
            //    Es lo mismo que: Bundle().apply { putString(Claves.PALABRA, palabra) }
            val argumentos = bundleOf(Claves.PALABRA to palabra)

            // 2) Se navega usando la ACCIÓN del grafo y se adjunta el Bundle.
            findNavController().navigate(R.id.action_uno_a_dos, argumentos)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
