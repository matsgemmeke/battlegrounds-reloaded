package nl.matsgemmeke.battlegrounds.item.representation;

import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class ItemPresenter {

    private final ItemRenderer itemRenderer;
    private final ItemTemplate itemTemplate;
    private final Map<String, String> placeholderValues;

    @Inject
    public ItemPresenter(ItemRenderer itemRenderer, @Assisted ItemTemplate itemTemplate) {
        this.itemRenderer = itemRenderer;
        this.itemTemplate = itemTemplate;
        this.placeholderValues = new HashMap<>();
    }

    public void setPlaceholderValue(String placeholder, String value) {
        placeholderValues.put(placeholder, value);
    }

    public boolean matches(ItemStack itemStack) {
        return itemRenderer.readTemplateId(itemStack)
                .map(templateId -> templateId.equals(itemTemplate.id()))
                .orElse(false);
    }

    public ItemStack update() {
        return itemRenderer.render(itemTemplate, placeholderValues);
    }
}
