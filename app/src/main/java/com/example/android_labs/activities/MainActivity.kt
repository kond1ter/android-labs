package com.example.android_labs.activities

import android.os.Bundle
import android.view.View
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentContainerView
import com.example.android_labs.entities.User
import com.example.android_labs.fragments.HomeFragment
import com.example.android_labs.fragments.OnboardFragment
import com.example.android_labs.fragments.SignInFragment
import com.example.android_labs.fragments.SignUpFragment

class MainActivity : BaseActivity() {

    private val containerId = View.generateViewId()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AndroidView(
                factory = { context ->
                    FragmentContainerView(context).apply {
                        id = containerId
                        if (savedInstanceState == null) {
                            (context as AppCompatActivity).supportFragmentManager.beginTransaction()
                                .replace(id, OnboardFragment())
                                .commit()
                        }
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    fun navigateToSignIn(user: User? = null, userEmail: String? = null) {
        supportFragmentManager.beginTransaction()
            .replace(containerId, SignInFragment())
            .commit()
    }

    fun navigateToSignUp(userEmail: String? = null) {
        supportFragmentManager.beginTransaction()
            .replace(containerId, SignUpFragment())
            .addToBackStack(null)
            .commit()
    }

    fun navigateToHome() {
        supportFragmentManager.beginTransaction()
            .replace(containerId, HomeFragment())
            .commit()
    }
}