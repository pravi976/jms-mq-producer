package com.enterprise.jms.producer.config;

import jakarta.annotation.PreDestroy;
import org.apache.activemq.broker.BrokerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddedBrokerConfig {
    private BrokerService brokerService;

    @Bean(initMethod = "start", destroyMethod = "stop")
    public BrokerService embeddedBroker() throws Exception {
        BrokerService broker = new BrokerService();
        broker.setBrokerName("regression-jms-broker");
        broker.setPersistent(false);
        broker.setUseJmx(false);
        broker.setSchedulerSupport(false);
        broker.addConnector("tcp://localhost:61618");
        this.brokerService = broker;
        return broker;
    }

    @PreDestroy
    public void stopBrokerQuietly() throws Exception {
        if (brokerService != null && brokerService.isStarted()) {
            brokerService.stop();
        }
    }
}
