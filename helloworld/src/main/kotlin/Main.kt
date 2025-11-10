import com.diacht.ktest.*
import com.diacht.ktest.compose.startTestUi
import org.example.helloworld.BuildConfig
import kotlin.math.*
import kotlinx.coroutines.*
import java.net.URL

fun seed(): String = "Makarenko-Ant"

fun labNumber(): Int = BuildConfig.LAB_NUMBER

suspend fun getNumberFromServer(message: String): Int {
    return withContext(Dispatchers.IO) {
        val url = URL("http://diacht.2vsoft.com/api/send-number?message=$message")
        val connection = url.openConnection()
        connection.connect()
        val input = connection.getInputStream()
        val buffer = ByteArray(128)
        val bytesRead = input.read(buffer)
        input.close()
        String(buffer, 0, bytesRead).toInt()
    }
}


suspend fun serverDataCalculate(strList: List<String>): Double = coroutineScope {
    val deferredResults = strList.map { str -> async { getNumberFromServer(str) } }
    val results = deferredResults.awaitAll()
    val sumSquares = results.sumOf { it.toDouble().pow(2) }
    ln(sumSquares)
}

fun main() = runBlocking {
    val data = listOf("x0", "x1", "x2", "x3", "x4", "x5", "x6")
    val result = serverDataCalculate(data)
    println(result)
   //startTestUi(seed(), labNumber())
}