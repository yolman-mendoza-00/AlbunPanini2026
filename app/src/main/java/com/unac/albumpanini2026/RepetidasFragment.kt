package com.unac.albumpanini2026

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RepetidasFragment : Fragment() {

    private lateinit var rv: RecyclerView
    private lateinit var db: LaminaDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_repetidas,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        rv = view.findViewById(R.id.rvLaminas)

        db = LaminaDatabase(requireContext())

        rv.layoutManager =
            LinearLayoutManager(requireContext())

        cargarRepetidas()

        val etRepetida =
            view.findViewById<EditText>(R.id.etRepetida)

        val etNueva =
            view.findViewById<EditText>(R.id.etNueva)

        val btnIntercambiar =
            view.findViewById<Button>(R.id.btnIntercambiar)

        btnIntercambiar.setOnClickListener {

            val repetidaTexto =
                etRepetida.text.toString().trim()

            val nuevaTexto =
                etNueva.text.toString().trim()

            if (
                repetidaTexto.isEmpty() ||
                nuevaTexto.isEmpty()
            ) {

                Toast.makeText(
                    requireContext(),
                    "Ingrese ambos números",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val repetida =
                repetidaTexto.toInt()

            val nueva =
                nuevaTexto.toInt()

            if (
                repetida < 1 || repetida > 576 ||
                nueva < 1 || nueva > 576
            ) {

                Toast.makeText(
                    requireContext(),
                    "Número inválido",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            db.intercambiar(
                repetida,
                nueva
            )

            etRepetida.setText("")
            etNueva.setText("")

            cargarRepetidas()

            Toast.makeText(
                requireContext(),
                "Intercambio realizado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onResume() {
        super.onResume()
        cargarRepetidas()
    }

    private fun cargarRepetidas() {

        rv.adapter =
            LaminaAdapter(
                db.obtenerRepetidas()
            )
    }
}