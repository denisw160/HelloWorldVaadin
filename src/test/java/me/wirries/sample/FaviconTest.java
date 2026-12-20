package me.wirries.sample;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies that the page links the favicon and that the icon is served.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class FaviconTest {

    @Autowired
    private RestTestClient client;

    @Test
    void pageLinksFavicon() {
        var page = client.get().uri("/")
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class).returnResult().getResponseBody();

        assertTrue(page != null && page.contains("href=\"icons/favicon.svg\""), page);
    }

    @Test
    void faviconIsServed() {
        client.get().uri("/icons/favicon.svg")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith("image/svg+xml");
    }
}
