package com.voltvpn.app.vpn

import android.net.VpnService
import android.content.Intent
import android.os.ParcelFileDescriptor

/**
 * Android VPNService lifecycle shell. A real engine adapter must establish and own
 * the TUN interface before this service can carry traffic.
 */
class VoltVpnService : VpnService() {
    private var tun: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Intentionally does not create a dummy tunnel or claim a false connected state.
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        runCatching { tun?.close() }
        tun = null
        super.onDestroy()
    }
}
