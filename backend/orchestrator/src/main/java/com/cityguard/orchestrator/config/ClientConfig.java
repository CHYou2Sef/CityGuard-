package com.cityguard.orchestrator.config;

import com.cityguard.orchestrator.client.SoapClient;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.cityguard.grpc.DispatchServiceGrpc;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class ClientConfig {

    @Value("${services.soap.url}")
    private String soapServiceUrl;

    @Value("${services.grpc.host}")
    private String grpcHost;

    @Value("${services.grpc.port}")
    private int grpcPort;

    @Bean
    public SoapClient soapClient(Jaxb2Marshaller marshaller) {
        SoapClient client = new SoapClient();
        client.setDefaultUri(soapServiceUrl);
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }

    @Bean
    public ManagedChannel managedChannel() {
        return ManagedChannelBuilder.forAddress(grpcHost, grpcPort)
                .usePlaintext()
                .build();
    }

    @Bean
    public DispatchServiceGrpc.DispatchServiceBlockingStub dispatchClient(ManagedChannel channel) {
        return DispatchServiceGrpc.newBlockingStub(channel);
    }
}
