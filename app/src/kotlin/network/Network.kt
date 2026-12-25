package ezek.ezekstranslator.network

import java.net.URL // https://docs.oracle.com/javase/8/docs/api/java/net/URL.html

import java.io.File
import java.io.FileOutputStream

// NOTE: Just using 'File(<str>)' will write to /data/data/<package>/files/<path>

/* Will eventually be separated out into different files */

/* Ref: https://stackoverflow.com/questions/15758856 */
// For callback, first long is downloaded bytes, second long is total bytes
fun downloadFileFromURL(urlStr : String, path : String, progress: ((Long, Long) -> Unit)? = null) {

    // TODO: Get file size from metadata.json instead
    val url = URL(urlStr);
    val connection = url.openConnection();
    connection.connect();
    val length = connection.contentLengthLong;

    url.openStream().use({
        input ->
        FileOutputStream(File(path)).use({
            output ->
            val buffer          = ByteArray(DEFAULT_BUFFER_SIZE);
            var bytesRead       = input.read(buffer);
            var bytesCopied     = 0L;

            while (bytesRead >= 0) {
                output.write(buffer, 0, bytesRead);
                bytesCopied += bytesRead;
                progress?.invoke(bytesCopied, length);
                bytesRead = input.read(buffer);
            }
        });
    });
}
