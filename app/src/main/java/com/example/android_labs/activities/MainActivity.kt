package com.example.android_labs.activities

import android.os.Bundle
import android.view.View
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentContainerView
import androidx.fragment.app.FragmentManager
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
                modifier = Modifier.fillMaxSize(),
                factory = { context ->
                    FragmentContainerView(context).apply {
                        id = containerId
                        if (savedInstanceState == null) {
                            supportFragmentManager.beginTransaction()
                                .replace(id, OnboardFragment())
                                .commit()
                        }
                    }
                }
            )
        }
    }

    fun navigateToSignUp(userEmail: String? = null) {
        supportFragmentManager.beginTransaction()
            .replace(containerId, SignUpFragment(userEmail))
            .addToBackStack("auth")
            .commit()
    }

    fun navigateToSignIn(user: User? = null, userEmail: String? = null) {
        supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        supportFragmentManager.beginTransaction()
            .replace(containerId, SignInFragment(user, userEmail))
            .commit()
    }

    fun navigateToHome() {
        supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        supportFragmentManager.beginTransaction()
            .replace(containerId, HomeFragment())
            .commit()
    }
}