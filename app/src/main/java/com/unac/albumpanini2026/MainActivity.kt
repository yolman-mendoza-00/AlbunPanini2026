package com.unac.albumpanini2026

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val tabLayout =
            findViewById<TabLayout>(R.id.tabLayout)

        val viewPager =
            findViewById<ViewPager2>(R.id.viewPager)

        viewPager.adapter =
            MainPagerAdapter(this)

        TabLayoutMediator(
            tabLayout,
            viewPager
        ) { tab, position ->

            tab.text = when(position) {

                0 -> "Pendientes"

                1 -> "Obtenidas"

                2 -> "Repetidas"

                else -> "Buscar"
            }

        }.attach()
    }
}