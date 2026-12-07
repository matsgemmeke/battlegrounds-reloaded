package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.PaperCommandManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReloadCommandExtensionTest {

    @Mock
    private PaperCommandManager commandManager;
    @Mock
    private ReloadCommand reloadCommand;
    @InjectMocks
    private ReloadCommandExtension reloadCommandExtension;

    @Test
    @DisplayName("configure initializes commands")
    void configure() {
        reloadCommandExtension.configure(commandManager);

        verify(commandManager).registerCommand(reloadCommand);
    }
}
