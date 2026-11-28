package ta.signal.base.exception;

/**
 * Root exception.
 */
public class RootException extends RuntimeException {

    public RootException(String message) {
        super(message);
    }

    public RootException(String message, Throwable cause) {
        super(message, cause);
    }
}
