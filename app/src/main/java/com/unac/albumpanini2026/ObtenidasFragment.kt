package com.unac.albumpanini2026

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ObtenidasFragment : Fragment() {

    private lateinit var rv: RecyclerView
    private lateinit var db: LaminaDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_obtenidas,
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

        cargarObtenidas()
    }

    override fun onResume() {
        super.onResume()
        cargarObtenidas()
    }

    private fun cargarObtenidas() {
        rv.adapter =
            LaminaAdapter(db.obtenerObtenidas())
    }
}