package nl.matsgemmeke.battlegrounds.reload;

import com.google.inject.Binder;
import com.google.inject.Module;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import nl.matsgemmeke.battlegrounds.command.CommandExtension;
import nl.matsgemmeke.battlegrounds.reload.command.ReloadCommandExtension;

public class ReloadModule implements Module {

    @Override
    public void configure(Binder binder) {
        binder.bind(ReloadManager.class).in(Singleton.class);

        Multibinder<CommandExtension> commandExtensionBinder = Multibinder.newSetBinder(binder, CommandExtension.class);
        commandExtensionBinder.addBinding().to(ReloadCommandExtension.class).in(Singleton.class);
    }
}
