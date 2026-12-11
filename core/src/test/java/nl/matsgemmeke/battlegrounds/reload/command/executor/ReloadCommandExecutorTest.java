package nl.matsgemmeke.battlegrounds.reload.command.executor;

import nl.matsgemmeke.battlegrounds.configuration.BattlegroundsConfiguration;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import org.bukkit.command.CommandSender;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ReloadCommandExecutorTest {

    @Mock
    private BattlegroundsConfiguration config;
    @Mock
    private CommandSender sender;
    @Mock
    private Translator translator;
    @InjectMocks
    private ReloadCommandExecutor commandExecutor;

    @Test
    @DisplayName("execute reloads config and sends confirmation message")
    void execute_successful() {

    }
}
