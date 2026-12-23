package nl.matsgemmeke.battlegrounds.reload;

import org.jspecify.annotations.Nullable;

public record ReloadResult(String name, boolean success, @Nullable Exception exception) {

    public static ReloadResult success(String name) {
        return new ReloadResult(name, true, null);
    }

    public static ReloadResult failure(String name, Exception exception) {
        return new ReloadResult(name, false, exception);
    }
}
