import com.kms.katalon.core.util.KeywordUtil
import CustomKeywords

// Konfigurasi Kafka Server & Topic
String bootstrapServers = "localhost:9092" // Ganti sesuai IP/Host Kafka Anda
String topic = "test-topic"
String groupId = "katalon-group"

// Panggil Custom Keyword Kafka Consumer
String message = CustomKeywords.'com.qa.KafkaHelper.consumeKafkaMessage'(bootstrapServers, topic, groupId)

if (message != null && !message.isEmpty()) {
    KeywordUtil.markPassed("Kafka Consumer berhasil menerima pesan: " + message)
} else {
    KeywordUtil.markFailed("Tidak ada pesan yang diterima dari topic Kafka: " + topic)
}