package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.BukkitCommandCompletionContext;
import co.aikar.commands.CommandCompletions;
import co.aikar.commands.PaperCommandManager;
import nl.matsgemmeke.battlegrounds.reload.command.completion.ReloadTargetCommandCompletionHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReloadCommandExtensionTest {

    @Mock
    private ReloadCommand reloadCommand;

    @Mock
    private ReloadTargetCommandCompletionHandler reloadTargetCommandCompletionHandler;

    @Mock
    private CommandCompletions<BukkitCommandCompletionContext> commandCompletions;
    @Mock
    private PaperCommandManager commandManager;

    @InjectMocks
    private ReloadCommandExtension reloadCommandExtension;

    @Test
    @DisplayName("configure initializes commands")
    void configure() {
        when(commandManager.getCommandCompletions()).thenReturn(commandCompletions);

        reloadCommandExtension.configure(commandManager);

        verify(commandManager).registerCommand(reloadCommand);
        verify(commandCompletions).registerCompletion("reload-targets", reloadTargetCommandCompletionHandler);
    }
}
