package UniLibrary;

public class Book {
    private String title, author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getAuthor() {return author;}
    public String getTitle() {return title;}

    @Override
    public String toString() { return title; }
}
