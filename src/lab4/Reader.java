package lab4;

public class Reader {
    private String name;
    private Book book;

    public Reader(){
        this.name = "";
        this.book = null;
    }

    public Reader(String name, Book book){
        this.name = name;
        this.book = book;
    }

    public Reader(Reader reader){
        this.name = reader.name;
        this.book = reader.book;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
