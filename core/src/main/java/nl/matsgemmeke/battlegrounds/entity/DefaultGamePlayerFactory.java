package nl.matsgemmeke.battlegrounds.entity;

import nl.matsgemmeke.battlegrounds.hitbox.provider.HitboxProvider;
import org.bukkit.entity.Player;

public interface DefaultGamePlayerFactory {

    GamePlayer create(Player player, EntityKey entityKey, HitboxProvider<Player> hitboxProvider);
}
