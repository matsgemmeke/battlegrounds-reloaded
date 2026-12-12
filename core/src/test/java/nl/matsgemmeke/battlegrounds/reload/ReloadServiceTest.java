package nl.matsgemmeke.battlegrounds.reload;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.logging.Logger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReloadServiceTest {

    private static final String NAME = "languages";

    @Mock
    private Logger logger;
    @InjectMocks
    private ReloadService reloadService;

    @Test
    @DisplayName("exists returns false when given entry name is not registered")
    void exists_notRegistered() {
        boolean exists = reloadService.exists(NAME);

        assertThat(exists).isFalse();
    }

    @Test
    @DisplayName("exists returns true when given entry name is registered")
    void exists_registered() {
        Reloader reloader = mock(Reloader.class);
        ReloadEntry entry = new ReloadEntry(NAME, 1, reloader);

        reloadService.register(entry);
        boolean exists = reloadService.exists(NAME);

        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("getReloadEntryNames returns list of reload entry names")
    void getReloadEntryNames() {
        Reloader reloader = mock(Reloader.class);
        ReloadEntry entry = new ReloadEntry(NAME, 1, reloader);

        reloadService.register(entry);
        List<String> reloadEntryNames = reloadService.getReloadEntryNames();

        assertThat(reloadEntryNames).containsExactly(NAME);
    }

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
        ReloadEntry entry = new ReloadEntry(NAME, 1, reloader);

        reloadService.register(entry);
        reloadService.reload(NAME);

        verify(logger).info("Attempting to reload languages");
        verify(reloader).reload();
        verify(logger).info("Successfully reloaded languages");
    }

    @Test
    @DisplayName("reloadAll reloads all registered components by priority order")
    void reloadAll() {
        Reloader reloaderHighPriority = mock(Reloader.class);
        ReloadEntry entryHighPriority = new ReloadEntry(NAME, 1, reloaderHighPriority);

        Reloader reloaderLowPriority = mock(Reloader.class);
        ReloadEntry entryLowPriority = new ReloadEntry("low priority", 2, reloaderLowPriority);

        reloadService.register(entryHighPriority);
        reloadService.register(entryLowPriority);
        reloadService.reloadAll();

        verify(logger).info("Attempting to reload languages");
        verify(logger).info("Attempting to reload low priority");

        InOrder inOrder = inOrder(reloaderHighPriority, reloaderLowPriority);
        inOrder.verify(reloaderHighPriority).reload();
        inOrder.verify(reloaderLowPriority).reload();

        verify(logger).info("Successfully reloaded languages");
        verify(logger).info("Successfully reloaded low priority");
    }
}
