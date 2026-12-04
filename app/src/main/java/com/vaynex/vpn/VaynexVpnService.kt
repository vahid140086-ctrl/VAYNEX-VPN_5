
package com.vaynex.vpn

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.net.VpnService
import android.os.Build
import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.content.pm.ServiceInfo
import libv2ray.CoreCallbackHandler
import libv2ray.CoreController
import libv2ray.Libv2ray

class VaynexVpnService : VpnService() {

    private var vpnInterface: ParcelFileDescriptor? = null
    private var controller: CoreController? = null

    companion object {
        const val ACTION_START = "com.vaynex.vpn.START"
        const val ACTION_STOP = "com.vaynex.vpn.STOP"

        private const val CHANNEL_ID = "vaynex_vpn"
        private const val NOTIFICATION_ID = 1001

        @Volatile
        var isRunning = false

        // اطلاعات VMess سرور خودت را اینجا قرار بده.
        private const val CONFIG = """
        {
          "log": {"loglevel": "warning"},
          "inbounds": [
            {
              "tag": "tun-in",
              "protocol": "tun",
              "settings": {
                "name": "vaynex0",
                "mtu": 1500,
                "autoOutboundsInterface": "auto"
              }
            }
          ],
          "outbounds": [
            {
              "tag": "proxy",
              "protocol": "vmess",
              "settings": {
                "vnext": [
                  {
                    "address": "shop.fasino.top",
                    "port": 2064,
                    "users": [
                      {
                        "id": "db4a184e-e977-4e99-84e3-7bfa38771000",
                        "alterId": 0,
                        "security": "auto"
                      }
                    ]
                  }
                ]
              },
              "streamSettings": {
                "network": "tcp",
                "security": "none"
              }
            }
          ]
        }
        """
    }

    override fun onBind(intent: Intent?): IBinder? {
        return super.onBind(intent)
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        when (intent?.action) {
            ACTION_START -> if (!isRunning) startVpn()
            ACTION_STOP -> stopVpn()
        }
        return START_NOT_STICKY
    }

    private fun createNotification(): Notification {
        val manager = getSystemService(NotificationManager::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    "VAYNEX VPN",
                    NotificationManager.IMPORTANCE_LOW
                )
            )
        }

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, CHANNEL_ID)
                .setContentTitle("VAYNEX VPN")
                .setContentText("VPN service is running")
                .setSmallIcon(android.R.drawable.stat_sys_warning)
                .setOngoing(true)
                .build()
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
                .setContentTitle("VAYNEX VPN")
                .setContentText("VPN service is running")
                .setSmallIcon(android.R.drawable.stat_sys_warning)
                .setOngoing(true)
                .build()
        }
    }

    private fun startVpn() {
        try {
            val notification = createNotification()

            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }

            val builder = Builder()
                .setSession("VAYNEX VPN")
                .setMtu(1500)
                .addAddress("10.10.0.2", 32)
                .addRoute("0.0.0.0", 0)
                .addDnsServer("1.1.1.1")

            builder.addDisallowedApplication(packageName)

            vpnInterface = builder.establish()
                ?: throw IllegalStateException("VPN interface creation failed")

            Libv2ray.initCoreEnv(filesDir.absolutePath, "")
            Libv2ray.touch()

            val callback = object : CoreCallbackHandler {
                override fun startup(): Long = 0L
                override fun shutdown(): Long = 0L
                override fun onEmitStatus(
                    code: Long,
                    message: String
                ): Long = 0L
            }

            controller = Libv2ray.newCoreController(callback)

            val tunFd = vpnInterface!!.fd
            val core = controller!!

            Thread {
                try {
                    core.startLoop(CONFIG, tunFd)
                    isRunning = core.isRunning
                    if (!isRunning) stopVpn()
                } catch (e: Exception) {
                    android.util.Log.e("VAYNEX", "Xray start failed", e)
                    stopVpn()
                }
            }.start()

        } catch (e: Exception) {
            android.util.Log.e("VAYNEX", "VPN setup failed", e)
            stopVpn()
        }
    }

    private fun stopVpn() {
        try {
            controller?.stopLoop()
        } catch (e: Exception) {
            android.util.Log.e("VAYNEX", "Stop error", e)
        }

        controller = null

        try {
            vpnInterface?.close()
        } catch (_: Exception) {
        }

        vpnInterface = null
        isRunning = false

        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onRevoke() {
        stopVpn()
        super.onRevoke()
    }

    override fun onDestroy() {
        stopVpn()
        super.onDestroy()
    }
}
