package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.*;
import nl.matsgemmeke.battlegrounds.reload.command.completion.ReloadTargetCommandCompletionHandler;
import nl.matsgemmeke.battlegrounds.reload.command.condition.ExistentReloadTargetCondition;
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
    private ExistentReloadTargetCondition existentReloadTargetCondition;

    @Mock
    private CommandCompletions<BukkitCommandCompletionContext> commandCompletions;
    @Mock
    private CommandConditions<BukkitCommandIssuer, BukkitCommandExecutionContext, BukkitConditionContext> commandConditions;
    @Mock
    private PaperCommandManager commandManager;

    @InjectMocks
    private ReloadCommandExtension reloadCommandExtension;

    @Test
    @DisplayName("configure initializes commands")
    void configure() {
        when(commandManager.getCommandCompletions()).thenReturn(commandCompletions);
        when(commandManager.getCommandConditions()).thenReturn(commandConditions);

        reloadCommandExtension.configure(commandManager);

        verify(commandManager).registerCommand(reloadCommand);
        verify(commandCompletions).registerCompletion("reload-targets", reloadTargetCommandCompletionHandler);
        verify(commandConditions).addCondition(String.class, "existent-reload-target", existentReloadTargetCondition);
    }
}
