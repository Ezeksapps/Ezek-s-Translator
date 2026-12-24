package ezek.ezekstranslator.structs

data class AvailableModel(
    val sourceLang : Lang,
    val targetLang : Lang,
    val checksum   : String,
    val size       : Int     // measured in bytes, visually shown in MiB
)
