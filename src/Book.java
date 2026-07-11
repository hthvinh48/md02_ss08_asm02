public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String display() {
        return "Title: " + this.title + ", Author: " + this.author + ", Price: " + this.price;
    }

    public static void main(String[] args) {
        Book book1 = new Book("Book 1", "Author 1", 50.00);
        System.out.println(book1.display());
    }
}
