public class Book extends Product {
    private String author;
    private String genre;
    private String publisher;


    public Book(String name, double price, int productquantity, String productID, String author, String genre, String publisher) {
        super(name, price, productquantity, productID);
        this.author = author;
        this.genre = genre;
        this.publisher = publisher;
    
    }

    public String getAuthor() {
        return author;
    }
    
    public String getGenre() {
        return genre;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
 
    @Override
    public String toString() {
        return "Book{" +
                super.toString() +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", publisher='" + publisher + '\'' +
                '}';
    }
}