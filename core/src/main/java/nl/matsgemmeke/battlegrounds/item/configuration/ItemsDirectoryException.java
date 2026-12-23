package nl.matsgemmeke.battlegrounds.item.configuration;

public class ItemsDirectoryException extends RuntimeException {

    public ItemsDirectoryException(String message) {
        super(message);
    }

    public ItemsDirectoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
