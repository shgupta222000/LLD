package JavaMaster.oops_basic;
//Task: LibraryBook class with:
//
//Fields: title, author, isAvailable
//
//Method: borrowBook() and returnBook()
//
//Override toString() to show book status
public class LibraryBook {
    String title;
    String author;
    boolean isAvailable;

    public LibraryBook(String title, String author)
    {
        this.title=title;
        this.author=author;

    }
    public void borrowBook()
    {
        if(isAvailable)
        {
            isAvailable=false;
            System.out.println(title + "has been borrowed");
        }
        else {
            System.out.println(title + "Currently Not available");
        }
    }
    public void returnBook(){
        if(!isAvailable)
        {
            isAvailable=true;
            System.out.println(title + "has been returned");
        }
        else {
            System.out.println(title + "was not borrowed");
        }
    }

    @Override
    public String toString()
    {
        return "\"" + title + "\" by " + author + " - " +
                (isAvailable ? "Available" : "Checked out");
    }

    public static void main(String[] args) {
        LibraryBook book = new LibraryBook("1984","Premchand");
        System.out.println(book);
        book.borrowBook();
        System.out.println(book);
        book.returnBook();
        System.out.println(book);
    }
}
