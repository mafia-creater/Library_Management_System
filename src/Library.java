import java.util.ArrayList;

public class Library {
    private static ArrayList<Book> books = new ArrayList<>();
    private static ArrayList<User> users = new ArrayList<>();

    void addBook(Book book){
        books.add(book);
        System.out.println("the book has been added");
    }
    void remove(Book book){
        books.remove(book);
        System.out.println("the book has been removed");
    }

    void issueBook(User user, Book book){
        user.addBooksIssued(book);
        book.setIssued(true);
    }

    void returnBook(User user, Book book){
        user.removeBooksIssued(book);
        book.returnBook();
    }

    void addUser(User user){
        users.add(user);
    }


    void displayBook(){
        for(Book b : books){
            System.out.println(b);
        }
    }

    void displayUser(){
        for (User u : users){
            System.out.println(u);
        }
    }



}
