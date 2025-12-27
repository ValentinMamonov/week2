public class Book {

    private String title;
    private Author author;

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    // Геттер и сеттер автора
    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    // Геттер/сеттер для названия
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}