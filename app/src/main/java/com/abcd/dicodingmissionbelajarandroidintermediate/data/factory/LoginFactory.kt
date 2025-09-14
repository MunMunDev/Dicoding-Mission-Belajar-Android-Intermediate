package com.abcd.dicodingmissionbelajarandroidintermediate.data.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.abcd.dicodingmissionbelajarandroidintermediate.utils.LoginPreferences
import com.abcd.dicodingmissionbelajarandroidintermediate.ui.activity.login.LoginViewModel

@Suppress("UNCHECKED_CAST")
class LoginFactory (
    private val preferences: LoginPreferences
): ViewModelProvider.NewInstanceFactory() {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(LoginViewModel::class.java))
            return LoginViewModel(preferences) as T

        throw IllegalArgumentException("Unknown ViewModel class : "+modelClass.name)
    }
}