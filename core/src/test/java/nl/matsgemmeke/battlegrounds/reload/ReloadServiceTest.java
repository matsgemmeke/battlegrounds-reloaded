package nl.matsgemmeke.battlegrounds.reload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class ReloadServiceTest {

    private static final String NAME = "languages";

    private ReloadService reloadService;

    @BeforeEach
    void setUp() {
        reloadService = new ReloadService();
    }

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
    @DisplayName("reload throws ReloadEntryNotFoundException when no entry by the given name is registered")
    void reload_unknownEntry() {
        assertThatThrownBy(() -> reloadService.reload(NAME))
                .isInstanceOf(ReloadEntryNotFoundException.class)
                .hasMessage("A reload entry by the name of \"languages\" doesn’t exist");
    }

    @Test
    @DisplayName("reload returns failed reload result for given entry when an exception occurs")
    void reload_failed() {
        RuntimeException exception = new RuntimeException();

        Reloader reloader = mock(Reloader.class);
        doThrow(exception).when(reloader).reload();

        ReloadEntry entry = new ReloadEntry(NAME, 1, reloader);

        reloadService.register(entry);
        ReloadResult result = reloadService.reload(NAME);

        assertThat(result.name()).isEqualTo(NAME);
        assertThat(result.success()).isFalse();
        assertThat(result.exception()).isEqualTo(exception);

        verify(reloader).reload();
    }

    @Test
    @DisplayName("reload returns successful reload result for given entry")
    void reload_successful() {
        Reloader reloader = mock(Reloader.class);
        ReloadEntry entry = new ReloadEntry(NAME, 1, reloader);

        reloadService.register(entry);
        ReloadResult result = reloadService.reload(NAME);

        assertThat(result.name()).isEqualTo(NAME);
        assertThat(result.success()).isTrue();
        assertThat(result.exception()).isNull();

        verify(reloader).reload();
    }

    @Test
    @DisplayName("reloadAll reloads all registered entries by priority order")
    void reloadAll() {
        RuntimeException exception = new RuntimeException();

        Reloader highPriorityReloader = mock(Reloader.class);
        ReloadEntry highPriorityEntry = new ReloadEntry(NAME, 1, highPriorityReloader);

        Reloader lowPriorityReloader = mock(Reloader.class);
        ReloadEntry lowPriorityEntry = new ReloadEntry("low priority", 3, lowPriorityReloader);

        Reloader exceptionReloader = mock(Reloader.class);
        doThrow(exception).when(exceptionReloader).reload();

        ReloadEntry exceptionEntry = new ReloadEntry("exception", 2, exceptionReloader);

        reloadService.register(highPriorityEntry);
        reloadService.register(lowPriorityEntry);
        reloadService.register(exceptionEntry);
        List<ReloadResult> results = reloadService.reloadAll();

        assertThat(results).satisfiesExactly(result -> {
            assertThat(result.name()).isEqualTo(NAME);
            assertThat(result.success()).isTrue();
            assertThat(result.exception()).isNull();
        }, result -> {
            assertThat(result.name()).isEqualTo("exception");
            assertThat(result.success()).isFalse();
            assertThat(result.exception()).isEqualTo(exception);
        }, result -> {
            assertThat(result.name()).isEqualTo("low priority");
            assertThat(result.success()).isTrue();
            assertThat(result.exception()).isNull();
        });

        InOrder inOrder = inOrder(highPriorityReloader, lowPriorityReloader, exceptionReloader);
        inOrder.verify(highPriorityReloader).reload();
        inOrder.verify(exceptionReloader).reload();
        inOrder.verify(lowPriorityReloader).reload();
    }
}
