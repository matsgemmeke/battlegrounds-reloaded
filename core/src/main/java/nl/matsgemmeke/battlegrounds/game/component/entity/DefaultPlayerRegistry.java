package nl.matsgemmeke.battlegrounds.game.component.entity;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.entity.DefaultGamePlayerFactory;
import nl.matsgemmeke.battlegrounds.entity.EntityKey;
import nl.matsgemmeke.battlegrounds.entity.GamePlayer;
import nl.matsgemmeke.battlegrounds.game.EntityContainer;
import nl.matsgemmeke.battlegrounds.game.GameContextProvider;
import nl.matsgemmeke.battlegrounds.game.GameKey;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.provider.HitboxProvider;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public class DefaultPlayerRegistry implements PlayerRegistry {

    private final DefaultGamePlayerFactory gamePlayerFactory;
    private final EntityContainer<GamePlayer> playerContainer;
    private final GameContextProvider gameContextProvider;
    private final GameKey gameKey;
    private final HitboxResolverRegistry hitboxResolverRegistry;

    @Inject
    public DefaultPlayerRegistry(DefaultGamePlayerFactory gamePlayerFactory, GameContextProvider gameContextProvider, GameKey gameKey, HitboxResolverRegistry hitboxResolverRegistry) {
        this.gamePlayerFactory = gamePlayerFactory;
        this.gameContextProvider = gameContextProvider;
        this.gameKey = gameKey;
        this.hitboxResolverRegistry = hitboxResolverRegistry;
        this.playerContainer = new EntityContainer<>();
    }

    @Override
    public Optional<GamePlayer> findByUniqueId(UUID uuid) {
        return playerContainer.getEntity(uuid);
    }

    @Override
    public Collection<GamePlayer> getAll() {
        return playerContainer.getEntities();
    }

    @Override
    public boolean isRegistered(UUID uniqueId) {
        return playerContainer.getEntity(uniqueId).isPresent();
    }

    @Override
    public void deregister(UUID uniqueId) {
        playerContainer.removeEntity(uniqueId);
        gameContextProvider.unregisterEntity(uniqueId);
    }

    @Override
    public GamePlayer register(Player player) {
        EntityKey entityKey = EntityKey.fromEntityType(player.getType());
        HitboxProvider<Player> hitboxProvider = hitboxResolverRegistry.resolveHitboxProvider(player);
        UUID playerId = player.getUniqueId();

        gameContextProvider.registerEntity(playerId, gameKey);

        GamePlayer gamePlayer = gamePlayerFactory.create(player, entityKey, hitboxProvider);
        playerContainer.addEntity(gamePlayer);

        return gamePlayer;
    }
}
