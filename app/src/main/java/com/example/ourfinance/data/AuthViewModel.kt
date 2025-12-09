package com.example.ourfinance.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ourfinance.utils.getLocationName
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.math.*

data class AuthState(
    val name: String = "",
    val role: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null,
    val inRadius: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null
)

class AuthViewModel(private val pref: AuthPreferences) : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> get() = _state


    fun onNameChange(v: String) {
        _state.value = _state.value.copy(name = v)
    }

    fun onRoleChange(v: String) {
        _state.value = _state.value.copy(role = v)
    }

    fun setLocation(lat: Double, lon: Double) {
        _state.value = _state.value.copy(latitude = lat, longitude = lon)

    }


    /** Lokasi target desa */
    private val desaLat = -7.96
    private val desaLon = 112.61

    /** Max radius dalam meter */
    private val maxRadius = 1000.0

    fun checkRadius() {
        val s = _state.value
        if (s.latitude == null || s.longitude == null) return

        val distance = hitungJarak(s.latitude, s.longitude, desaLat, desaLon)
        val allowed = distance <= maxRadius

        _state.value = _state.value.copy(
            inRadius = allowed,
            error = if (!allowed) "Anda berada di luar area desa, tidak bisa login" else null,
            successMessage = if (allowed) "Anda berada dalam desa, silakan login." else null
        )
    }

    /** Rumus Haversine */
    private fun hitungJarak(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6371000.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)

        val a = sin(dLat/2).pow(2.0) +
                cos(Math.toRadians(lat1)) *
                cos(Math.toRadians(lat2)) *
                sin(dLon/2).pow(2.0)

        return 2 * R * asin(sqrt(a))
    }

    fun setError(msg: String?) {
        _state.value = _state.value.copy(error = msg)
    }


    fun login(onDone: () -> Unit) {
        val s = _state.value

        if (s.name.isEmpty() || s.role.isEmpty()) {
            _state.value = _state.value.copy(error = "Nama dan role wajib diisi")
            return
        }

        if (!s.inRadius) {
            _state.value = _state.value.copy(error = "Tidak dapat login: Anda di luar radius.")
            return
        }

        viewModelScope.launch {
            pref.saveAuth(s.name, s.role)
            onDone()
        }
    }
}
