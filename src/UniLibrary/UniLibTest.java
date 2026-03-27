package UniLibrary;

public class UniLibTest {
    public static void main(String[] args){
        Professor professor = new Professor("Dr. Smith");
        Book book = new Book("Clean Code", "Robert Martin");

        LibrarySystem library = new LibrarySystem();
        library.checkout(professor, book);
    }
}
