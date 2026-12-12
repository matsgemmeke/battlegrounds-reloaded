package nl.matsgemmeke.battlegrounds.reload.command.condition;

import co.aikar.commands.BukkitCommandExecutionContext;
import co.aikar.commands.BukkitCommandIssuer;
import co.aikar.commands.ConditionContext;
import co.aikar.commands.ConditionFailedException;
import nl.matsgemmeke.battlegrounds.i18n.Replacement;
import nl.matsgemmeke.battlegrounds.i18n.TranslationKey;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExistentReloadTargetConditionTest {

    private static final String TARGET = "config";

    @Mock
    private BukkitCommandExecutionContext execContext;
    @Mock
    private ConditionContext<BukkitCommandIssuer> conditionContext;
    @Mock
    private ReloadService reloadService;
    @Mock
    private Translator translator;
    @InjectMocks
    private ExistentReloadTargetCondition condition;

    @Test
    @DisplayName("validateCondition does nothing when given target is null")
    void validateCondition_nullTarget() {
        assertThatCode(() -> condition.validateCondition(conditionContext, execContext, null)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("validateCondition does nothing when given target is registered as a reload entry")
    void validateCondition_existentReloadTarget() {
        when(reloadService.exists(TARGET)).thenReturn(true);

        assertThatCode(() -> condition.validateCondition(conditionContext, execContext, TARGET)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = { "reload target not exists" })
    @NullSource
    @DisplayName("validationCondition throws ConditionFailedException when arena does not exist")
    void validateCondition_nonexistentReloadTarget(String message) {
        when(reloadService.exists(TARGET)).thenReturn(false);
        when(translator.translateLegacyText(eq(TranslationKey.RELOAD_TARGET_NOT_EXISTS.getPath()), any(Replacement[].class))).thenReturn(Optional.ofNullable(message));

        assertThatThrownBy(() -> condition.validateCondition(conditionContext, execContext, TARGET))
                .isInstanceOf(ConditionFailedException.class)
                .hasMessage(message);
    }
}
