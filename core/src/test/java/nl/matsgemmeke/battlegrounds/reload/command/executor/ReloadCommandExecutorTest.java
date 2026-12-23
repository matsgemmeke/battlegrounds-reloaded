package nl.matsgemmeke.battlegrounds.reload.command.executor;

import nl.matsgemmeke.battlegrounds.i18n.Message;
import nl.matsgemmeke.battlegrounds.i18n.Replacement;
import nl.matsgemmeke.battlegrounds.i18n.TranslationKey;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.reload.ReloadResult;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import org.bukkit.command.CommandSender;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReloadCommandExecutorTest {

    private static final String TARGET = "config";

    @Mock
    private CommandSender sender;
    @Mock
    private Logger logger;
    @Mock
    private ReloadService reloadService;
    @Mock
    private Translator translator;
    @InjectMocks
    private ReloadCommandExecutor commandExecutor;

    @Test
    @DisplayName("reloadAll reloads all reload entries and sends successful message")
    void reloadAll_successful() {
        ReloadResult reloadResult = new ReloadResult(TARGET, true, null);
        Message reloadAllSuccessMessage = mock(Message.class);

        when(reloadService.reloadAll()).thenReturn(List.of(reloadResult));
        when(translator.translateMessage(TranslationKey.RELOAD_ALL_SUCCESS.getPath())).thenReturn(Optional.of(reloadAllSuccessMessage));

        commandExecutor.reloadAll(sender);

        verify(reloadAllSuccessMessage).send(sender);
    }

    @Test
    @DisplayName("reloadAll reloads all reload entries and sends failed message")
    void reloadAll_failed() {
        RuntimeException exception1 = new RuntimeException();
        ReloadResult reloadResult1 = new ReloadResult(TARGET, false, exception1);
        RuntimeException exception2 = new RuntimeException();
        ReloadResult reloadResult2 = new ReloadResult("languages", false, exception2);
        Message reloadAllFailedMessage = mock(Message.class);

        when(reloadService.reloadAll()).thenReturn(List.of(reloadResult1, reloadResult2));
        when(translator.translateMessage(eq(TranslationKey.RELOAD_ALL_FAILED.getPath()), any(Replacement[].class))).thenReturn(Optional.of(reloadAllFailedMessage));

        commandExecutor.reloadAll(sender);

        ArgumentCaptor<Replacement[]> replacementsCaptor = ArgumentCaptor.forClass(Replacement[].class);
        verify(translator).translateMessage(eq(TranslationKey.RELOAD_ALL_FAILED.getPath()), replacementsCaptor.capture());

        assertThat(replacementsCaptor.getValue()).satisfiesExactly(replacement -> {
            assertThat(replacement.key()).isEqualTo("targets");
            assertThat(replacement.value()).isEqualTo("config, languages");
        });

        verify(reloadAllFailedMessage).send(sender);
        verify(logger).log(Level.SEVERE, "Failed to reload entry config", exception1);
        verify(logger).log(Level.SEVERE, "Failed to reload entry languages", exception2);
    }

    @Test
    @DisplayName("reload reloads given target and sends successful message")
    void reload_successful() {
        ReloadResult reloadResult = new ReloadResult(TARGET, true, null);
        Message reloadTargetSuccessMessage = mock(Message.class);

        when(reloadService.reload(TARGET)).thenReturn(reloadResult);
        when(translator.translateMessage(eq(TranslationKey.RELOAD_TARGET_SUCCESS.getPath()), any(Replacement[].class))).thenReturn(Optional.of(reloadTargetSuccessMessage));

        commandExecutor.reload(sender, TARGET);

        ArgumentCaptor<Replacement[]> replacementsCaptor = ArgumentCaptor.forClass(Replacement[].class);
        verify(translator).translateMessage(eq(TranslationKey.RELOAD_TARGET_SUCCESS.getPath()), replacementsCaptor.capture());

        assertThat(replacementsCaptor.getValue()).satisfiesExactly(replacement -> {
            assertThat(replacement.key()).isEqualTo("target");
            assertThat(replacement.value()).isEqualTo(TARGET);
        });

        verify(reloadTargetSuccessMessage).send(sender);
    }

    @Test
    @DisplayName("reload reloads given target and sends failed message")
    void reload_failed() {
        RuntimeException exception = new RuntimeException();
        ReloadResult reloadResult = new ReloadResult(TARGET, false, exception);
        Message reloadTargetFailedMessage = mock(Message.class);

        when(reloadService.reload(TARGET)).thenReturn(reloadResult);
        when(translator.translateMessage(eq(TranslationKey.RELOAD_TARGET_FAILED.getPath()), any(Replacement[].class))).thenReturn(Optional.of(reloadTargetFailedMessage));

        commandExecutor.reload(sender, TARGET);

        ArgumentCaptor<Replacement[]> replacementsCaptor = ArgumentCaptor.forClass(Replacement[].class);
        verify(translator).translateMessage(eq(TranslationKey.RELOAD_TARGET_FAILED.getPath()), replacementsCaptor.capture());

        assertThat(replacementsCaptor.getValue()).satisfiesExactly(replacement -> {
            assertThat(replacement.key()).isEqualTo("target");
            assertThat(replacement.value()).isEqualTo(TARGET);
        });

        verify(reloadTargetFailedMessage).send(sender);
        verify(logger).log(Level.SEVERE, "Failed to reload entry config", exception);
    }
}
