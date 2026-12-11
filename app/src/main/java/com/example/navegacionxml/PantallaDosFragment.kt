package com.example.navegacionxml

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.navegacionxml.databinding.FragmentPantallaDosBinding

/**
 * Pantalla 2: RECIBE la palabra, la muestra y la REENVÍA a la pantalla 3
 * junto con un dato nuevo (la cantidad de letras, un Int).
 */
class PantallaDosFragment : Fragment() {

    private var _binding: FragmentPantallaDosBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPantallaDosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // El Bundle que se pasó en navigate(...) llega como `arguments`.
        // requireArguments() falla con un mensaje claro si no llegó ninguno.
        val palabra = requireArguments().getString(Claves.PALABRA).orEmpty()
        val letras = palabra.length

        binding.textoPalabra.text = getString(R.string.recibida, palabra)
        binding.textoLetras.text = getString(R.string.letras, letras)

        binding.botonSiguiente.setOnClickListener {
            // Un Bundle puede llevar varios valores y de distintos tipos.
            val argumentos = bundleOf(
                Claves.PALABRA to palabra,
                Claves.LETRAS to letras,
            )
            findNavController().navigate(R.id.action_dos_a_tres, argumentos)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
