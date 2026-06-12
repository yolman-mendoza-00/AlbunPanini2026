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

class PendientesFragment : Fragment() {

    private lateinit var db: LaminaDatabase
    private lateinit var rvPendientes: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_pendientes,
            container,
            false
        )
    }

    override fun onResume() {
        super.onResume()
        cargarPendientes()
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        db = LaminaDatabase(requireContext())

        rvPendientes =
            view.findViewById(R.id.rvPendientes)

        val etNumero =
            view.findViewById<EditText>(R.id.etNumeroLamina)

        val btnRegistrar =
            view.findViewById<Button>(R.id.btnRegistrar)

        rvPendientes.layoutManager =
            LinearLayoutManager(requireContext())

        cargarPendientes()

        btnRegistrar.setOnClickListener {

            val texto =
                etNumero.text.toString().trim()

            if (texto.isEmpty()) {

                Toast.makeText(
                    requireContext(),
                    "Ingrese un número",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val numero = texto.toInt()

            if (numero < 1 || numero > 576) {

                Toast.makeText(
                    requireContext(),
                    "Número inválido",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            db.registrarLamina(numero)

            etNumero.setText("")

            cargarPendientes()

            Toast.makeText(
                requireContext(),
                "Lámina registrada",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun cargarPendientes() {

        val pendientes =
            db.obtenerPendientes()

        rvPendientes.adapter =
            LaminaAdapter(pendientes)
    }

    companion object {
        fun newInstance() = PendientesFragment()
    }
}