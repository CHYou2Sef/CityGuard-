package com.cityguard.orchestrator.client;

import com.cityguard.soap.zoning.GetZoningRequest;
import com.cityguard.soap.zoning.GetZoningResponse;
import com.cityguard.soap.zoning.ZoningInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

public class SoapClient extends WebServiceGatewaySupport {

    private static final Logger log = LoggerFactory.getLogger(SoapClient.class);

    public ZoningInfo getZoningInfo(String locationId) {
        GetZoningRequest request = new GetZoningRequest();
        request.setLocationId(locationId);

        log.info("Requesting zoning info for location: " + locationId);

        GetZoningResponse response = (GetZoningResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        // Note: No SoapActionCallback needed if WSDL doesn't enforce SoapAction,
        // or we can add it if Service A requires it.

        return response.getZoningInfo();
    }
}
