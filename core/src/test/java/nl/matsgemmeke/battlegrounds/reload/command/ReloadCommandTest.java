package nl.matsgemmeke.battlegrounds.reload.command;

import nl.matsgemmeke.battlegrounds.reload.command.executor.ReloadCommandExecutor;
import org.bukkit.command.CommandSender;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReloadCommandTest {

    @Mock
    private ReloadCommandExecutor reloadCommandExecutor;
    @InjectMocks
    private ReloadCommand reloadCommand;

    @Test
    @DisplayName("onDefault delegates to reload command executor")
    void onDefault() {
        CommandSender sender = mock(CommandSender.class);

        reloadCommand.onDefault(sender, null);

        verify(reloadCommandExecutor).reloadAll(sender);
    }
}
