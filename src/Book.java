public class Book{
    private String title;
    private String author;
    private int numberOfPages;
    private boolean isIssued = false;

    Book(String title, String author, int numberOfPages){
        this.title = title;
        this.author = author;
        this.numberOfPages = numberOfPages;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public int getNumberOfPages(){
        return numberOfPages;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }

    public String toString(){
        return "Book [title= " + title + ", author = " +author + ", number of pages = " + numberOfPages + " isIssued: " + isIssued + "]";
    }

    void issuedBook(){
        if(isIssued) {
            System.out.println("The book is already issue");
            return;
        }
        isIssued = true;
        System.out.println("your book has been issued");
    }
    void returnBook(){
        if (!isIssued){
            System.out.println("You cant return this book");
            return;
        }
        isIssued = false;

        System.out.println("The book has been returned");

    }
}