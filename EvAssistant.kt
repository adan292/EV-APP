class EvAssistant {
    fun responder(mensaje: String): String {
        val texto = mensaje.lowercase()
        return when {
            texto.contains("organiza") -> "Ya lo revisé. Voy a ordenar tus archivos."
            texto.contains("recuerdame") -> "Entendido. Lo programo y te aviso."
            texto.contains("manda") -> "Listo, mensaje programado. Yo me encargo."
            else -> "Hola, soy EV. ¿En qué te ayudo?"
        }
    }
}