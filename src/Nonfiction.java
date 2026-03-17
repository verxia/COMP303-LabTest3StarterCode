public class Nonfiction implements Book {

    private final String aTitle;
    private final String aAuthor;
    private final double aDeweyDecimal; // Special field for non-fiction books
    private boolean aBorrowed;

    public Nonfiction(String pTitle, String pAuthor, double pDeweyDecimal) {
        aTitle = pTitle;
        aAuthor = pAuthor;
        aDeweyDecimal = pDeweyDecimal;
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
