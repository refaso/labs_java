package lab4;

public class Book {
    private String title;
    private String author;
    private int day;
    private int numMonth;


    public Book(){ this.title = ""; this.author = ""; this.day = 0; this.numMonth = 0;
    }

    public Book(String title, String author, int day, int numMonth){
        this.title = title;
        this.author = author;
        this.day = day;
        this.numMonth = numMonth;
    }

    public Book(Book book){
        this.title = book.title;
        this.author = book.author;
        this.day = book.day;
        this.numMonth = book.numMonth;
    }

    public String getAuthor() { return this.author;
    }

    public void setAuthor(String author) { this.author = author;
    }

    public int getDay() { return this.day;
    }

    public void setDay(int day) { this.day = day;
    }

    public int getNumMonth() { return this.numMonth;
    }

    public void setNumMonth(int numMonth) { this.numMonth = numMonth;
    }

    public String getTitle() { return this.title;
    }

    public void setTitle(String title) {this.title = title;
    }

    public void vovr(int daySdachi, int monthSdachi, String name){
        if ((getDay() > daySdachi && getNumMonth() == monthSdachi) || (getNumMonth() > monthSdachi))
            System.out.printf("%s не сдал книгу вовремя\n", name);
        else System.out.printf("%s сдал книгу вовремя\n", name);
    }

}
