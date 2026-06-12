package com.unac.albumpanini2026

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch

class BuscarJugadorFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return inflater.inflate(
            R.layout.fragment_buscar_jugador,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val etJugador =
            view.findViewById<EditText>(R.id.etJugador)

        val btnBuscar =
            view.findViewById<Button>(R.id.btnBuscar)

        val ivJugador =
            view.findViewById<ImageView>(R.id.ivJugador)

        val tvInfo =
            view.findViewById<TextView>(R.id.tvInfo)

        btnBuscar.setOnClickListener {

            val nombre =
                etJugador.text.toString().trim()

            if (nombre.isEmpty()) {

                Toast.makeText(
                    requireContext(),
                    "Ingrese un nombre",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            viewLifecycleOwner.lifecycleScope.launch {

                try {

                    val respuesta =
                        RetrofitClient.api.buscarJugador(nombre)

                    val jugador =
                        respuesta.player?.firstOrNull()

                    if (jugador == null) {

                        tvInfo.text =
                            "Jugador no encontrado"

                        ivJugador.setImageDrawable(null)

                        return@launch
                    }

                    tvInfo.text =
                        """
                        Nombre: ${jugador.strPlayer}
                        
                        Nacionalidad: ${jugador.strNationality}
                        
                        Equipo: ${jugador.strTeam}
                        
                        Posición: ${jugador.strPosition}
                        """.trimIndent()

                    Glide.with(requireContext())
                        .load(jugador.strThumb)
                        .into(ivJugador)

                } catch (e: Exception) {

                    tvInfo.text =
                        "Error consultando la API"
                }
            }
        }
    }
}