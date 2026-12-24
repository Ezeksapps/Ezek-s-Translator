package ezek.ezekstranslator.utils

/* Utility functions for handling disk read/write operations and general file handling */

fun getFileSizeInMiB(bytes : Int) : Int {
    return bytes / (1024 * 1024);
}
