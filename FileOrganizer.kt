import android.os.Environment
import java.io.File

class FileOrganizer {

    fun organizar(): String {
        val descargas = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val baseEV = File(Environment.getExternalStorageDirectory(), "EV")
        val carpetaFotos = File(baseEV, "Fotos")
        val carpetaDocs = File(baseEV, "Documentos")
        val carpetaMusica = File(baseEV, "Música")

        carpetaFotos.mkdirs()
        carpetaDocs.mkdirs()
        carpetaMusica.mkdirs()

        var movidos = 0
        descargas.listFiles()?.forEach { archivo ->
            val destino = when {
                archivo.name.endsWith(".jpg") || archivo.name.endsWith(".png") -> File(carpetaFotos, archivo.name)
                archivo.name.endsWith(".pdf") || archivo.name.endsWith(".docx") -> File(carpetaDocs, archivo.name)
                archivo.name.endsWith(".mp3") -> File(carpetaMusica, archivo.name)
                else -> null
            }
            if (destino != null) {
                archivo.renameTo(destino)
                movidos++
            }
        }
        return "Listo. Organicé $movidos archivos en la carpeta EV."
    }
}