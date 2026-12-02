package nl.matsgemmeke.battlegrounds;

import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public final class TestUtils {

    public static NamespacedKey createNamespacedKey(String key) {
        Plugin plugin = mock(Plugin.class);
        when(plugin.namespace()).thenReturn("battlegrounds");

        return new NamespacedKey(plugin, key);
    }
}
