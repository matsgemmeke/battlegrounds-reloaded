package nl.matsgemmeke.battlegrounds.entity;

import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
import org.bukkit.entity.Player;

public interface DefaultGamePlayerFactory {

    GamePlayer create(Player player, EntityKey entityKey, HitboxResolver<Player> hitboxResolver);
}
