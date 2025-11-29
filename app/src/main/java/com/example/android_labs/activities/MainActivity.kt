package com.example.android_labs.activities

import android.content.Context
import android.os.Bundle
import android.widget.FrameLayout
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.fragment.app.FragmentContainerView
import com.example.android_labs.R
import androidx.navigation.fragment.NavHostFragment

val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings_data_store")

class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            FragmentContainerView(this).apply {
                id = R.id.nav_host_fragment
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
            }
        )

        if (savedInstanceState == null) {
            val navHost = NavHostFragment.Companion.create(R.navigation.navigation_graph)
            supportFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment, navHost)
                .setPrimaryNavigationFragment(navHost)
                .commit()
        }
    }
}