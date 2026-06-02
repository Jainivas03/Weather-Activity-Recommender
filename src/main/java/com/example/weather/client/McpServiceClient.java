package com.example.weather.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "mcp-api")
public interface McpServiceClient {

    @GET
    @Path("/get")
    String getMcpGreeting();
}
