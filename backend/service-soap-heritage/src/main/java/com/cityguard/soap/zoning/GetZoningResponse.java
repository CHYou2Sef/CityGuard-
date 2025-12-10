//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v3.0.0 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
// Généré le : 2025.12.10 à 08:35:11 PM GMT+01:00 
//


package com.cityguard.soap.zoning;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour anonymous complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="zoningInfo" type="{http://cityguard.com/soap/zoning}zoningInfo"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "zoningInfo"
})
@XmlRootElement(name = "getZoningResponse")
public class GetZoningResponse {

    @XmlElement(required = true)
    protected ZoningInfo zoningInfo;

    /**
     * Obtient la valeur de la propriété zoningInfo.
     * 
     * @return
     *     possible object is
     *     {@link ZoningInfo }
     *     
     */
    public ZoningInfo getZoningInfo() {
        return zoningInfo;
    }

    /**
     * Définit la valeur de la propriété zoningInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link ZoningInfo }
     *     
     */
    public void setZoningInfo(ZoningInfo value) {
        this.zoningInfo = value;
    }

}
