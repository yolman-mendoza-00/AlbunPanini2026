package com.unac.albumpanini2026

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class MainPagerAdapter(
    activity: AppCompatActivity
) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {

        return when(position) {
            0 -> PendientesFragment()

            1 -> ObtenidasFragment()

            2 -> RepetidasFragment()

            else -> BuscarJugadorFragment()
        }
    }
}