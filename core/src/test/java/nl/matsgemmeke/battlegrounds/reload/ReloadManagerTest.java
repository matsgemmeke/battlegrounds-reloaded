package nl.matsgemmeke.battlegrounds.reload;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.logging.Logger;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReloadManagerTest {

    private static final String NAME = "languages";

    @Mock
    private Logger logger;
    @InjectMocks
    private ReloadManager reloadManager;

    @Test
    @DisplayName("reload does nothing when given component is not registered")
    void reload_unknownComponent() {
        reloadManager.reload(NAME);

        verifyNoInteractions(logger);
    }

    @Test
    @DisplayName("reload reloads given component")
    void reload_successful() {
        Reloadable component = this.createComponent(NAME);

        reloadManager.register(component);
        reloadManager.reload(NAME);

        verify(logger).info("Attempting to reload component languages");
        verify(component).reload();
        verify(logger).info("Successfully reloaded component languages");
    }

    @Test
    @DisplayName("reloadAll reloads all registered components")
    void reloadAll() {
        Reloadable component = this.createComponent(NAME);

        reloadManager.register(component);
        reloadManager.reloadAll();

        verify(logger).info("Attempting to reload component languages");
        verify(component).reload();
        verify(logger).info("Successfully reloaded component languages");
    }

    private Reloadable createComponent(String name) {
        Reloadable reloadable = mock(Reloadable.class);
        when(reloadable.name()).thenReturn(name);
        return reloadable;
    }
}
