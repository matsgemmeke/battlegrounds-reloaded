package nl.matsgemmeke.battlegrounds.util;

import com.google.inject.Binder;
import com.google.inject.Module;
import org.bukkit.inventory.ItemStack;

public class UtilModule implements Module {

    @Override
    public void configure(Binder binder) {
        binder.bind(ItemStackFactory.class).toInstance(ItemStack::new);
    }
}
