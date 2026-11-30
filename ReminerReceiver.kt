import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val texto = intent.getStringExtra("texto") ?: "Recordatorio de EV"

        // 1. Crear canal de notificación
        val channelId = "EV_RECORDATORIOS"
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Recordatorios EV",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Recordatorios de EV"
            }
            notificationManager.createNotificationChannel(channel)
        }

        // 2. Mostrar notificación
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("EV - Recordatorio")
            .setContentText(texto)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(System.currentTimeMillis().toInt(), notification)

        // 3. EV habla el recordatorio en voz alta
        val voice = VoiceManager(context)
        voice.hablar("Recordatorio: $texto")
    }
}