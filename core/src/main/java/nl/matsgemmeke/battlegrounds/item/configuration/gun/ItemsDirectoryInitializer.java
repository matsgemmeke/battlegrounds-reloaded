package nl.matsgemmeke.battlegrounds.item.configuration.gun;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ResourceLoader;
import nl.matsgemmeke.battlegrounds.resource.ResourceLocator;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

public class ItemsDirectoryInitializer {

    private final File itemsDirectory;
    private final ResourceLoader resourceLoader;
    private final ResourceLocator resourceLocator;
    private final String itemsResourcePath;

    @Inject
    public ItemsDirectoryInitializer(
            @Named("ItemsFolder") File itemsDirectory,
            ResourceLoader resourceLoader,
            ResourceLocator resourceLocator,
            @Named("itemsResourcePath") String itemsResourcePath
    ) {
        this.itemsDirectory = itemsDirectory;
        this.resourceLoader = resourceLoader;
        this.resourceLocator = resourceLocator;
        this.itemsResourcePath = itemsResourcePath;
    }

    public void initializeItemsDirectory() {
        if (itemsDirectory.exists()) {
            return;
        }

        if (!itemsDirectory.mkdirs()) {
            throw new ItemsDirectoryException("Could not create items directory: " + itemsDirectory.getAbsolutePath());
        }

        this.copyResourcesFiles(itemsDirectory);
    }

    private void copyResourcesFiles(File itemsDirectory) {
        URI uri = this.getResourcesURI();
        Path target = itemsDirectory.toPath();

        try {
            resourceLoader.copyResource(uri, target);
        } catch (IOException ex) {
            throw new ItemsDirectoryException("Could not copy preset items to " + itemsDirectory.getAbsolutePath(), ex);
        }
    }

    private URI getResourcesURI() {
        URL url = resourceLocator.locate(itemsResourcePath)
                .orElseThrow(() -> new ItemsDirectoryException("Preset folder '%s' is missing from the plugin jar".formatted(itemsResourcePath)));

        try {
            return url.toURI();
        } catch (URISyntaxException ex) {
            throw new ItemsDirectoryException("Invalid URI for preset folder: " + url, ex);
        }
    }
}
