package nl.matsgemmeke.battlegrounds.resource;

import java.net.URL;
import java.util.Optional;

public class ResourceLocator {

    public Optional<URL> locate(String path) {
        return Optional.ofNullable(this.getClass().getResource(path));
    }
}
