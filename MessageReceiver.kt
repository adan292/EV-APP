import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class MessageReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val tipo = intent.getStringExtra("tipo")
        val numero = intent.getStringExtra("numero") ?: ""
        val mensaje = intent.getStringExtra("mensaje") ?: ""

        val scheduler = MessageScheduler(context)
        val voice = VoiceManager(context)

        if (tipo == "sms") {
            scheduler.enviarSMSAhora(numero, mensaje)
            voice.hablar("Mensaje enviado a $numero")
        } else if (tipo == "whatsapp") {
            scheduler.abrirWhatsApp(numero, mensaje)
            voice.hablar("Te dejé listo el mensaje de WhatsApp para $numero")
        }
    }
}