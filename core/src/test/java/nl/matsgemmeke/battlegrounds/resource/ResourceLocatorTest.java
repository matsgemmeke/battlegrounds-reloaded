package nl.matsgemmeke.battlegrounds.resource;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.URL;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class ResourceLocatorTest {

    private final ResourceLocator resourceLocator = new ResourceLocator();

    @Test
    @DisplayName("locate returns empty optional when given path does not correspond with a resource")
    void locate_invalidPath() {
        Optional<URL> urlOptional = resourceLocator.locate("/fail");

        assertThat(urlOptional).isEmpty();
    }

    @Test
    @DisplayName("locate returns optional with corresponding URL when given path does not correspond with a resource")
    void locate_successful() {
        Optional<URL> urlOptional = resourceLocator.locate("/items");

        assertThat(urlOptional).hasValueSatisfying(url -> {
            assertThat(url.toString()).endsWith("/items");
        });
    }
}
