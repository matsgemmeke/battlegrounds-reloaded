package nl.matsgemmeke.battlegrounds.reload.command.completion;

import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collection;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReloadTaskCommandCompletionHandlerTest {

    private static final List<String> RELOAD_TASK_NAMES = List.of("config", "language");

    @Mock
    private ReloadService reloadService;
    @InjectMocks
    private ReloadTaskCommandCompletionHandler commandCompletionHandler;

    @Test
    @DisplayName("getCompletions returns reload task names from reload service")
    void getCompletions() {
        when(reloadService.getReloadTaskNames()).thenReturn(RELOAD_TASK_NAMES);

        Collection<String> commandCompletions = commandCompletionHandler.getCompletions(null);

        assertThat(commandCompletions).containsAll(RELOAD_TASK_NAMES);
    }
}
