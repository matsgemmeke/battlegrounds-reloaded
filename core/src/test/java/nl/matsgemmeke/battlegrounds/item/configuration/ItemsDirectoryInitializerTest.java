package nl.matsgemmeke.battlegrounds.item.configuration;

import nl.matsgemmeke.battlegrounds.configuration.ResourceLoader;
import nl.matsgemmeke.battlegrounds.item.configuration.gun.ItemsDirectoryException;
import nl.matsgemmeke.battlegrounds.item.configuration.gun.ItemsDirectoryInitializer;
import nl.matsgemmeke.battlegrounds.resource.ResourceLocator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemsDirectoryInitializerTest {

    private static final String ITEMS_RESOURCE_PATH = "/items";

    @TempDir
    private Path tempDir;
    @Mock
    private ResourceLoader resourceLoader;
    @Mock
    private ResourceLocator resourceLocator;

    @Test
    @DisplayName("initializeItemsDirectory does nothing when items directory already exists")
    void initializeItemsDirectory_itemsDirectoryExists() {
        File itemsDirectory = tempDir.toFile();

        ItemsDirectoryInitializer initializer = new ItemsDirectoryInitializer(itemsDirectory, resourceLoader, resourceLocator, ITEMS_RESOURCE_PATH);
        initializer.initializeItemsDirectory();

        verifyNoInteractions(resourceLoader);
    }

    @Test
    @DisplayName("initializeItemsDirectory throws ItemsDirectoryException when items directory fails to create")
    void initializeItemsDirectory_creationFail() throws IOException {
        // Parent is a file, so mkdirs() fails
        File blocker = tempDir.resolve("blocker").toFile();
        blocker.createNewFile();

        File itemsDirectory = new File(blocker, "items");

        ItemsDirectoryInitializer initializer = new ItemsDirectoryInitializer(itemsDirectory, resourceLoader, resourceLocator, ITEMS_RESOURCE_PATH);

        assertThatThrownBy(initializer::initializeItemsDirectory)
                .isInstanceOf(ItemsDirectoryException.class)
                .hasMessageStartingWith("Could not create items directory:");

        verifyNoInteractions(resourceLoader);
    }

    @Test
    @DisplayName("initializeItemsDirectory throws ItemsDirectoryException when resource path is invalid")
    void initializeItemsDirectory_invalidResourcePath() {
        File itemsDirectory = tempDir.resolve("items").toFile();

        when(resourceLocator.locate("/fail")).thenReturn(Optional.empty());

        ItemsDirectoryInitializer initializer = new ItemsDirectoryInitializer(itemsDirectory, resourceLoader, resourceLocator, "/fail");

        assertThatThrownBy(initializer::initializeItemsDirectory)
                .isInstanceOf(ItemsDirectoryException.class)
                .hasMessage("Preset folder '/fail' is missing from the plugin jar");

        verifyNoInteractions(resourceLoader);
    }

    @Test
    @DisplayName("initializeItemsDirectory throws ItemsDirectoryException when resource url is invalid")
    void initializeItemsDirectory_invalidResourceUrl() throws MalformedURLException {
        File itemsDirectory = tempDir.resolve("items").toFile();
        URL url = new URL("file:/invalid path");

        when(resourceLocator.locate(ITEMS_RESOURCE_PATH)).thenReturn(Optional.of(url));

        ItemsDirectoryInitializer initializer = new ItemsDirectoryInitializer(itemsDirectory, resourceLoader, resourceLocator, ITEMS_RESOURCE_PATH);

        assertThatThrownBy(initializer::initializeItemsDirectory)
                .isInstanceOf(ItemsDirectoryException.class)
                .hasMessage("Invalid URI for preset folder: file:/invalid path");

        verifyNoInteractions(resourceLoader);
    }

    @Test
    @DisplayName("initializeItemsDirectory throws ItemsDirectoryException when an errors occurs while copying resources")
    void initializeItemsDirectory_copyResourcesError() throws IOException {
        File itemsDirectory = tempDir.resolve("items").toFile();

        when(resourceLocator.locate(ITEMS_RESOURCE_PATH)).thenCallRealMethod();
        doThrow(new IOException("error")).when(resourceLoader).copyResource(any(URI.class), any(Path.class));

        ItemsDirectoryInitializer initializer = new ItemsDirectoryInitializer(itemsDirectory, resourceLoader, resourceLocator, ITEMS_RESOURCE_PATH);

        assertThatThrownBy(initializer::initializeItemsDirectory)
                .isInstanceOf(ItemsDirectoryException.class)
                .hasMessageStartingWith("Could not copy preset items to");
    }

    @Test
    @DisplayName("initializeItemsDirectory copies resources to items directory")
    void initializeItemsDirectory_successful() throws IOException {
        File itemsDirectory = tempDir.resolve("items").toFile();
        Path itemsDirectoryPath = itemsDirectory.toPath();

        when(resourceLocator.locate(ITEMS_RESOURCE_PATH)).thenCallRealMethod();

        ItemsDirectoryInitializer initializer = new ItemsDirectoryInitializer(itemsDirectory, resourceLoader, resourceLocator, ITEMS_RESOURCE_PATH);
        initializer.initializeItemsDirectory();

        verify(resourceLoader).copyResource(argThat(url -> url.toString().endsWith("/items")), eq(itemsDirectoryPath));
    }
}
