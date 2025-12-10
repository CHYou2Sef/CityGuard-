package com.cityguard.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.springframework.context.ApplicationContext;

/**
 * Configures the Spring Web Services framework.
 * Enables automatic WSDL generation at /ws/zoning.wsdl
 */
@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        // Map SOAP requests to /ws/*
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "zoning")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema zoningSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("ZoningPort");
        wsdl11Definition.setLocationUri("/ws"); // Base usage URI
        wsdl11Definition.setTargetNamespace("http://cityguard.com/soap/zoning");
        wsdl11Definition.setSchema(zoningSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema zoningSchema() {
        return new SimpleXsdSchema(new ClassPathResource("zoning.xsd"));
    }
}
