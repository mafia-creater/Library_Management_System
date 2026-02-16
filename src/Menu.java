import java.util.Scanner;

public class Menu {

    Menu() {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int input;

        do {
            System.out.println("""
                    Welcome to the library management app

                    1 Add Book
                    2 Add User
                    3 Issue Book
                    4 Return Book
                    5 Show Books
                    6 Show Users
                    0 Exit
                    """);

            System.out.print("Enter your choice: ");
            input = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (input) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter number of pages: ");
                    int pages = sc.nextInt();
                    sc.nextLine();

                    Book book = new Book(title, author, pages);
                    library.addBook(book);

                    System.out.println("Book added!");
                    break;
                case 2:
                    System.out.println("Enter User name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter User age");
                    int age = sc.nextInt();
                    sc.nextLine();

                    User user = new User(name, age);
                    library.addUser(user);

                    System.out.println("New user added successfully");
                    break;

                case 3:



                    break;

                case 5:
                    library.displayBook();
                    break;
                case 6:
                    library.displayUser();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (input != 0);
    }
}
