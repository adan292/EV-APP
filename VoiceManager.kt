import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class VoiceManager(context: Context) {
    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("es", "ES")
                tts?.setSpeechRate(1.0f)
                tts?.setPitch(1.1f) // Voz un poco más aguda, como EV
            }
        }
    }

    fun hablar(texto: String) {
        tts?.speak(texto, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    fun saludar() {
        hablar("Hola, soy EV. Sistemas en línea. ¿En qué te ayudo hoy?")
    }
}