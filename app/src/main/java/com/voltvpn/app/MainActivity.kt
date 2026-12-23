package com.voltvpn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voltvpn.app.ui.VoltHomeScreen
import com.voltvpn.app.ui.theme.VoltTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VoltTheme { VoltHomeScreen() } }
    }
}
