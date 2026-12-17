package com.example.appproyecto

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.appproyecto.ui.navigation.Navegacion
import com.example.appproyecto.ui.theme.AppProyectoTheme

class MainActivity : ComponentActivity() {

    // Permiso que Android 17 exige para conectarse a un servidor de la red local
    // (en el emulador, el computador donde corre el backend).
    private val permisoRedLocal = "android.permission.ACCESS_LOCAL_NETWORK"

    // Muestra el diálogo del sistema y recibe la respuesta (true = aceptó).
    // No necesitamos hacer nada con la respuesta: si aceptó, la app ya puede conectarse.
    private val solicitarPermiso =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        pedirPermisoRedLocal()
        setContent {
            AppProyectoTheme {
                Navegacion()
            }
        }
    }

    // Si el permiso aún no está concedido, pide al usuario que lo acepte.
    // Solo aplica en Android 17 (API 37) o superior; en versiones anteriores no existe.
    private fun pedirPermisoRedLocal() {
        if (Build.VERSION.SDK_INT < 37) return

        val concedido = ContextCompat.checkSelfPermission(this, permisoRedLocal) ==
                PackageManager.PERMISSION_GRANTED

        if (!concedido) {
            solicitarPermiso.launch(permisoRedLocal)
        }
    }
}