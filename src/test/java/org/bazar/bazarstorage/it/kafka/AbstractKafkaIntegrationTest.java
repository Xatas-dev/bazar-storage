package org.bazar.bazarstorage.it.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.bazar.bazarstorage.it.AbstractIntegrationTest;
import org.bazar.bazarstorage.it.testutil.TestDataTransformUtil;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.utils.KafkaTestUtils;

import java.util.Map;
import java.util.concurrent.TimeUnit;

public class AbstractKafkaIntegrationTest extends AbstractIntegrationTest {
    private final ObjectMapper mapper = TestDataTransformUtil.getTestObjectMapper();

    protected Producer<String, String> getKafkaProducer(EmbeddedKafkaBroker embeddedKafka) {
        Map<String, Object> producerProps = KafkaTestUtils.producerProps(embeddedKafka);
        return new KafkaProducer<>(
                producerProps,
                new StringSerializer(),
                new StringSerializer()
        );
    }

    protected void sendMessage(Producer<String, String> producer, String topicName, String key, Object message) throws Exception {
        String payload = mapper.writeValueAsString(message);

        producer.send(new ProducerRecord<>(topicName, key, payload)).get(10, TimeUnit.SECONDS);
    }
}
