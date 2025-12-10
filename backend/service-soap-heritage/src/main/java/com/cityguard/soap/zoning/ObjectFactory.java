//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v3.0.0 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
// Généré le : 2025.12.10 à 08:35:11 PM GMT+01:00 
//


package com.cityguard.soap.zoning;

import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.cityguard.soap.zoning package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.cityguard.soap.zoning
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetZoningRequest }
     * 
     */
    public GetZoningRequest createGetZoningRequest() {
        return new GetZoningRequest();
    }

    /**
     * Create an instance of {@link GetZoningResponse }
     * 
     */
    public GetZoningResponse createGetZoningResponse() {
        return new GetZoningResponse();
    }

    /**
     * Create an instance of {@link ZoningInfo }
     * 
     */
    public ZoningInfo createZoningInfo() {
        return new ZoningInfo();
    }

}
