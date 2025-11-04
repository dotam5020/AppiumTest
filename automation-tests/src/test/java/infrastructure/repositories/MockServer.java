package infrastructure.repositories;

import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class MockServer {
    public static void main(String[] args) {
        WireMockServer server = new WireMockServer(8080);
        server.start();
        configureFor("localhost", 8080);
        server.stubFor(get(urlEqualTo("api/login"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("{ \"status\": \"200\", \"data\": [{\"id\":1, \"name\":\"0973488362\"}] }")));
        System.out.println("WireMock Server is running at http://localhost:8080");
    }
}
