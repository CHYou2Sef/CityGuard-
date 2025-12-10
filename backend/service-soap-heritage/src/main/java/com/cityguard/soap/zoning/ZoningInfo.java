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
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour zoningInfo complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="zoningInfo"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="locationId" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="zoneType" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="constructionYear" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="flammableDbRisk" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="floodRisk" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "zoningInfo", propOrder = {
    "locationId",
    "zoneType",
    "constructionYear",
    "flammableDbRisk",
    "floodRisk"
})
public class ZoningInfo {

    @XmlElement(required = true)
    protected String locationId;
    @XmlElement(required = true)
    protected String zoneType;
    protected int constructionYear;
    protected boolean flammableDbRisk;
    protected boolean floodRisk;

    /**
     * Obtient la valeur de la propriété locationId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLocationId() {
        return locationId;
    }

    /**
     * Définit la valeur de la propriété locationId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLocationId(String value) {
        this.locationId = value;
    }

    /**
     * Obtient la valeur de la propriété zoneType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZoneType() {
        return zoneType;
    }

    /**
     * Définit la valeur de la propriété zoneType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZoneType(String value) {
        this.zoneType = value;
    }

    /**
     * Obtient la valeur de la propriété constructionYear.
     * 
     */
    public int getConstructionYear() {
        return constructionYear;
    }

    /**
     * Définit la valeur de la propriété constructionYear.
     * 
     */
    public void setConstructionYear(int value) {
        this.constructionYear = value;
    }

    /**
     * Obtient la valeur de la propriété flammableDbRisk.
     * 
     */
    public boolean isFlammableDbRisk() {
        return flammableDbRisk;
    }

    /**
     * Définit la valeur de la propriété flammableDbRisk.
     * 
     */
    public void setFlammableDbRisk(boolean value) {
        this.flammableDbRisk = value;
    }

    /**
     * Obtient la valeur de la propriété floodRisk.
     * 
     */
    public boolean isFloodRisk() {
        return floodRisk;
    }

    /**
     * Définit la valeur de la propriété floodRisk.
     * 
     */
    public void setFloodRisk(boolean value) {
        this.floodRisk = value;
    }

}
