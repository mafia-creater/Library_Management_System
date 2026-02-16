
import java.util.ArrayList;

public class User {

    private ArrayList<Book> booksIssued = new ArrayList<>();
    private String name;
    private int age;

    User(String name, int age){
        this.name = name;
        this.age = age;
    }

    public ArrayList<Book> getBooksIssued() {
        return booksIssued;
    }

    public String toString(){
        return "User [ name = " + name + ", age = " + age + "]" ;
    }

    public  void addBooksIssued(Book bookIssued) {
        booksIssued.add(bookIssued);
    }

    public void removeBooksIssued(Book bookIssued){
        booksIssued.remove(bookIssued);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}
