package nl.matsgemmeke.battlegrounds.reload;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.logging.Logger;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReloadServiceTest {

    private static final String NAME = "languages";

    @Mock
    private Logger logger;
    @InjectMocks
    private ReloadService reloadService;

    @Test
    @DisplayName("reload does nothing when given component is not registered")
    void reload_unknownComponent() {
        reloadService.reload(NAME);

        verifyNoInteractions(logger);
    }

    @Test
    @DisplayName("reload reloads given component")
    void reload_successful() {
        Reloader reloader = mock(Reloader.class);
        ReloadableEntry entry = new ReloadableEntry(NAME, 1, reloader);

        reloadService.register(entry);
        reloadService.reload(NAME);

        verify(logger).info("Attempting to reload component languages");
        verify(reloader).reload();
        verify(logger).info("Successfully reloaded component languages");
    }

    @Test
    @DisplayName("reloadAll reloads all registered components by priority order")
    void reloadAll() {
        Reloader reloaderHighPriority = mock(Reloader.class);
        ReloadableEntry entryHighPriority = new ReloadableEntry(NAME, 1, reloaderHighPriority);

        Reloader reloaderLowPriority = mock(Reloader.class);
        ReloadableEntry entryLowPriority = new ReloadableEntry("low priority", 2, reloaderLowPriority);

        reloadService.register(entryHighPriority);
        reloadService.register(entryLowPriority);
        reloadService.reloadAll();

        verify(logger).info("Attempting to reload component languages");
        verify(logger).info("Attempting to reload component low priority");

        InOrder inOrder = inOrder(reloaderHighPriority, reloaderLowPriority);
        inOrder.verify(reloaderHighPriority).reload();
        inOrder.verify(reloaderLowPriority).reload();

        verify(logger).info("Successfully reloaded component languages");
        verify(logger).info("Successfully reloaded component low priority");
    }
}
