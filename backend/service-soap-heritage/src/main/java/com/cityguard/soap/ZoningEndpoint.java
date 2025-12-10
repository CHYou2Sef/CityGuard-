package com.cityguard.soap;

import com.cityguard.soap.model.ZoningEntity;
import com.cityguard.soap.zoning.GetZoningRequest;
import com.cityguard.soap.zoning.GetZoningResponse;
import com.cityguard.soap.zoning.ZoningInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

/**
 * The SOAP Endpoint. This is like a "Controller" in REST.
 * It receives XML requests (unmarshalled to Java objects) and returns XML
 * responses.
 */
@Endpoint
public class ZoningEndpoint {

    // Must match the namespace in zoning.xsd
    private static final String NAMESPACE_URI = "http://cityguard.com/soap/zoning";

    private final ZoningRepository zoningRepository;

    @Autowired
    public ZoningEndpoint(ZoningRepository zoningRepository) {
        this.zoningRepository = zoningRepository;
    }

    /**
     * Handles the <getZoningRequest> XML.
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getZoningRequest")
    @ResponsePayload
    public GetZoningResponse getZoning(@RequestPayload GetZoningRequest request) {
        GetZoningResponse response = new GetZoningResponse();

        // Fetch from DB using JPA (findById returns Optional)
        return zoningRepository.findById(request.getLocationId())
                .map(entity -> {
                    // Map JPA Entity -> SOAP XML Object
                    ZoningInfo info = new ZoningInfo();
                    info.setLocationId(entity.getLocationId());
                    info.setZoneType(entity.getZoneType());
                    info.setConstructionYear(entity.getConstructionYear());
                    info.setFlammableDbRisk(entity.isFlammableDbRisk());
                    info.setFloodRisk(entity.isFloodRisk());

                    GetZoningResponse resp = new GetZoningResponse();
                    resp.setZoningInfo(info);
                    return resp;
                })
                .orElseGet(() -> {
                    // Return "Unknown" if not found in DB
                    ZoningInfo info = new ZoningInfo();
                    info.setLocationId(request.getLocationId());
                    info.setZoneType("UNKNOWN");

                    GetZoningResponse resp = new GetZoningResponse();
                    resp.setZoningInfo(info);
                    return resp;
                });
    }
}
