package nl.matsgemmeke.battlegrounds.item.configuration.gun;

public class ItemsDirectoryException extends RuntimeException {

    public ItemsDirectoryException(String message) {
        super(message);
    }

    public ItemsDirectoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
