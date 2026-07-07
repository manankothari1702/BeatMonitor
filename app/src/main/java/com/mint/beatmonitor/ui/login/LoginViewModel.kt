package com.mint.beatmonitor.ui.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mint.beatmonitor.data.repository.BeatRepository
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BeatRepository(application)
    private val _loginState = MutableLiveData<LoginState>(LoginState.Idle)
    val loginState: LiveData<LoginState> = _loginState

    fun login(badgeNumber: String, password: String) {
        _loginState.value = LoginState.Loading
        viewModelScope.launch {
            val result = repository.login(badgeNumber, password)
            result.fold(
                onSuccess = {
                    _loginState.value = LoginState.Success
                },
                onFailure = { error ->
                    val message = when {
                        error.message?.contains("401") == true -> "Invalid badge number or password"
                        error.message?.contains("Unable to resolve host") == true -> "No internet connection"
                        else -> "Login failed. Please try again."
                    }
                    _loginState.value = LoginState.Error(message)
                }
            )
        }
    }
}
