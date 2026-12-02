package nl.matsgemmeke.battlegrounds.item.representation;

public interface ItemPresenterFactory {

    ItemPresenter create(ItemTemplate itemTemplate);
}
