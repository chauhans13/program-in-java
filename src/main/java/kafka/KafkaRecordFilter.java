package kafka;

import kafka.bean.PpsrRequestWrapperBean;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.streams.StreamsConfig;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

public class KafkaRecordFilter {
    public void filterRecords(Properties props, String topic, String pollMS) {
        try (KafkaConsumer<String, String> kafkaConsumer = new KafkaConsumer<>(props)) {
            kafkaConsumer.subscribe(Collections.singletonList(topic));
            while (true) {
                ConsumerRecords<String, String> records = kafkaConsumer.poll(Duration.ofMillis(Long.parseLong(pollMS)));
                for (ConsumerRecord<String, String> record : records) {
                    PpsrRequestWrapperBean requestWrapper = deserialize(record.value());
                    if (requestWrapper != null && checkRecord(topic,requestWrapper, records)) {
                        // Process the record or add it to a list
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private PpsrRequestWrapperBean deserialize(String value) {
        // Implement deserialization logic here
        return null; // Replace this with actual deserialization logic
    }

    private boolean checkRecord(String topic,PpsrRequestWrapperBean requestWrapper, ConsumerRecords<String, String> records) {
       /* int count = records.records(topic)
                           .stream()
                           .map(record -> deserialize(record.value()))
                           .filter(bean -> bean != null && bean.getRid().equals(requestWrapper.getRid()))
                           .count();
        return Integer.valueOf(requestWrapper.getTotal()) == count;*/
        return false;
    }

    public static void main(String[] args) {
        Properties props = new Properties();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "group-id");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());

        KafkaRecordFilter recordFilter = new KafkaRecordFilter();
        recordFilter.filterRecords(props, "your-topic", "1000");
    }
}
