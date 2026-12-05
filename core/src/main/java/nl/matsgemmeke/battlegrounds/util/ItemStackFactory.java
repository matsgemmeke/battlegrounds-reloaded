package nl.matsgemmeke.battlegrounds.util;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public interface ItemStackFactory {

    ItemStack create(Material material);
}
