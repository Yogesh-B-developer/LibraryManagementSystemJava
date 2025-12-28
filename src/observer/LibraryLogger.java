package observer;

import java.util.logging.Logger;

public class LibraryLogger implements LibraryObserver {
    private static final Logger logger = Logger.getLogger(LibraryLogger.class.getName());

    @Override
    public void update(String message) {
        logger.info(message);
    }
}
