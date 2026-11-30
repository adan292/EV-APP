import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.telephony.SmsManager
import java.util.Calendar

class MessageScheduler(private val context: Context) {

    // --- OPCIÓN 1: SMS REAL, se envía solo ---
    fun programarSMS(numero: String, mensaje: String, hora: Int, minuto: Int): String {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hora)
            set(Calendar.MINUTE, minuto)
            set(Calendar.SECOND, 0)
            if (timeInMillis < System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }

        val intent = Intent(context, MessageReceiver::class.java).apply {
            putExtra("tipo", "sms")
            putExtra("numero", numero)
            putExtra("mensaje", mensaje)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            pendingIntent
        )

        return "Listo. SMS para $numero programado a las $hora:$minuto. EV lo enviará sola."
    }

    // --- OPCIÓN 2: WhatsApp, EV lo deja listo ---
    fun programarWhatsApp(numero: String, mensaje: String, hora: Int, minuto: Int): String {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hora)
            set(Calendar.MINUTE, minuto)
            set(Calendar.SECOND, 0)
            if (timeInMillis < System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }

        val intent = Intent(context, MessageReceiver::class.java).apply {
            putExtra("tipo", "whatsapp")
            putExtra("numero", numero)
            putExtra("mensaje", mensaje)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            pendingIntent
        )

        return "Listo. A las $hora:$minuto EV te abrirá WhatsApp con el mensaje para $numero ya escrito."
    }

    // --- Función que envía el SMS de verdad ---
    fun enviarSMSAhora(numero: String, mensaje: String) {
        try {
            val smsManager = SmsManager.getDefault()
            smsManager.sendTextMessage(numero, null, mensaje, null, null)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // --- Función que abre WhatsApp ---
    fun abrirWhatsApp(numero: String, mensaje: String) {
        // El número debe ir con código de país, ej: 584121234567 para Venezuela
        val url = "https://wa.me/$numero?text=${Uri.encode(mensaje)}"
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }
}