package com.example.carrentv1.Screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class PaymentViewModel : ViewModel() {

    private val db = Firebase.firestore

    // 👉 carId compartido entre Compose y MainActivity
    var carId: String? = null

    private val _googlePaySuccess = MutableStateFlow(false)
    val googlePaySuccess: StateFlow<Boolean> = _googlePaySuccess

    fun onGooglePayApproved() {
        viewModelScope.launch {
            try {
                carId?.let {
                    db.collection("coches").document(it).delete().await()
                }
                _googlePaySuccess.value = true
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun reset() {
        _googlePaySuccess.value = false
    }
}