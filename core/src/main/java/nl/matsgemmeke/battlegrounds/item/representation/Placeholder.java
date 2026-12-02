package nl.matsgemmeke.battlegrounds.item.representation;

public enum Placeholder {

    ITEM_NAME("name"),
    LOADED_AMOUNT("loaded-amount"),
    MAGAZINE_AMMO("magazine-ammo"),
    RESERVE_AMMO("reserve-ammo"),
    RESERVE_AMOUNT("reserve-amount");

    private final String key;

    Placeholder(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }
}
