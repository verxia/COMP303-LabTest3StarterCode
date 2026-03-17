public class Novel implements Book {

    private final String aTitle;
    private final String aAuthor;
    private final NovelGenre aGenre;  // Special field for novels
    private boolean aBorrowed;

    public Novel(String pTitle, String pAuthor, NovelGenre pGenre) {
        aTitle = pTitle;
        aAuthor = pAuthor;
        aGenre = pGenre;
        aBorrowed = false;
    }

    public void markBorrowed() {
        aBorrowed = true;
    }

    public void markReturned() {
        aBorrowed = false;
    }

    public boolean isBorrowed() {
        return aBorrowed;
    }

    public String getTitle() {
        return aTitle;
    }
    
}
