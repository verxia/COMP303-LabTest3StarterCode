import java.util.ArrayList;
import java.util.List;

public class User {

    private final List<Book> aBooks;
    private final String aName;

    public User(String pName){
        aName = pName;
        aBooks = new ArrayList<Book>();
    }

    // Return true if book is successfully borrowed
    public boolean borrowBook(Book pBook) {
        if (pBook.isBorrowed()) {
            return false;
        }
        aBooks.add(pBook);
        pBook.markBorrowed();
        return true;
    }

    // Return true if book is successfully returned
    public boolean returnBook(Book pBook) {
        boolean returnSucessful = aBooks.remove(pBook);
        if (returnSucessful) {
            pBook.markReturned();
            return true;
        }
        return false;
    }

    // Display books that the user has currently borrowed
    public void displayBooks() {
        if (aBooks.size() == 0) {
            System.out.println(aName + " has no borrowed books.");
            return;
        }
        System.out.print("Books borrowed by " + aName + ": ");
        for (int i = 0; i < aBooks.size()-1; i++){
            System.out.print(aBooks.get(i).getTitle() + ", ");
        }
        System.out.print(aBooks.getLast().getTitle() + ".");
        System.out.println();
    }
}
