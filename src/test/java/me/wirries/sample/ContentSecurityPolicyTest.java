package me.wirries.sample;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

/**
 * Verifies that Vaadin sends its strict, nonce-based Content Security Policy with the page.
 * <p>
 * Tests run in development mode, where Vaadin only reports violations ({@code Content-Security-Policy-Report-Only}).
 * The enforced {@code Content-Security-Policy} header of the production build is checked by the Docker smoke test in CI.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ContentSecurityPolicyTest {

    @Autowired
    private RestTestClient client;

    @Test
    void pageIsServedWithStrictPolicy() {
        client.get().uri("/")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueMatches("Content-Security-Policy-Report-Only", ".*script-src 'nonce-[^']+' 'strict-dynamic'.*");
    }
}
