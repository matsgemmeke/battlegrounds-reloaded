package nl.matsgemmeke.battlegrounds.item.representation;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nl.matsgemmeke.battlegrounds.item.PersistentDataEntry;
import nl.matsgemmeke.battlegrounds.util.ItemStackFactory;
import nl.matsgemmeke.battlegrounds.util.NamespacedKeyCreator;
import nl.matsgemmeke.battlegrounds.util.UUIDDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class ItemRenderer {

    private static final String TEMPLATE_ID_KEY = "template-id";

    private final ItemStackFactory itemStackFactory;
    private final MiniMessage miniMessage;
    private final NamespacedKeyCreator namespacedKeyCreator;
    @Nullable
    private NamespacedKey templateIdKey;

    @Inject
    public ItemRenderer(ItemStackFactory itemStackFactory, MiniMessage miniMessage, NamespacedKeyCreator namespacedKeyCreator) {
        this.itemStackFactory = itemStackFactory;
        this.miniMessage = miniMessage;
        this.namespacedKeyCreator = namespacedKeyCreator;
    }

    public Optional<UUID> readTemplateId(ItemStack itemStack) {
        NamespacedKey templateIdKey = this.getTemplateIdKey();

        return Optional.ofNullable(itemStack.getItemMeta())
                .map(ItemMeta::getPersistentDataContainer)
                .map(pdc -> pdc.get(templateIdKey, UUIDDataType.getInstance()));
    }

    public ItemStack render(ItemTemplate itemTemplate, Map<String, String> values) {
        NamespacedKey templateIdKey = this.getTemplateIdKey();
        ItemStack itemStack = itemStackFactory.create(itemTemplate.material());
        ItemMeta itemMeta = itemStack.getItemMeta();

        // In case the item stack does not come with an item meta, only return the item stack as is
        if (itemMeta == null) {
            return itemStack;
        }

        String displayName = itemTemplate.displayName();
        Integer damage = itemTemplate.damage();

        itemMeta.setUnbreakable(itemTemplate.unbreakable());

        itemTemplate.itemFlags().forEach(itemMeta::addItemFlags);

        if (displayName != null) {
            TagResolver[] tagResolvers = this.createTagResolvers(values);
            Component component = miniMessage.deserialize(displayName, tagResolvers);

            itemMeta.displayName(component);
        }

        if (damage != null && itemMeta instanceof Damageable) {
            ((Damageable) itemMeta).setDamage(damage);
        }

        PersistentDataContainer persistentDataContainer = itemMeta.getPersistentDataContainer();
        persistentDataContainer.set(templateIdKey, UUIDDataType.getInstance(), itemTemplate.id());

        itemTemplate.dataEntries().forEach(dataEntry -> this.setDataEntry(persistentDataContainer, dataEntry));

        itemStack.setItemMeta(itemMeta);

        return itemStack;
    }

    private TagResolver[] createTagResolvers(Map<String, String> values) {
        return values.entrySet().stream()
                .map(entry -> Placeholder.parsed(entry.getKey(), entry.getValue()))
                .toArray(TagResolver[]::new);
    }

    private <T, Z> void setDataEntry(PersistentDataContainer container, PersistentDataEntry<T, Z> entry) {
        container.set(entry.key(), entry.type(), entry.value());
    }

    private NamespacedKey getTemplateIdKey() {
        if (templateIdKey != null) {
            return templateIdKey;
        }

        return (templateIdKey = namespacedKeyCreator.create(TEMPLATE_ID_KEY));
    }
}
