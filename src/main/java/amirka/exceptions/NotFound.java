package amirka.exceptions;

public class NotFound extends RuntimeException {
    public NotFound(long id) {
        super("Using the id " + id + "nothing could be found!");
    }
}

