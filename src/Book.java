public interface Book {
    String getTitle();
    boolean isBorrowed();
    void markBorrowed();
    void markReturned();
}
