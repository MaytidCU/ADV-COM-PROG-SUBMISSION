public class InvalidTaskManagerException extends Exception {
    public InvalidTaskManagerException(String msg) {
        super(msg);
    }

    public InvalidTaskManagerException(String msg, Throwable res) {
        super(msg, res);
    }
}
