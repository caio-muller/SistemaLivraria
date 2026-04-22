package classes;

public class Book {
    private String name;
    private int pages;
    private double price;
    private String author;
    private Boolean available;

    public Book(String name, int pages, double price, String author) {
        this.name = name;
        this.pages = pages;
        this.price = price;
        this.author = author;
        this.available = true;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPages() {
        return this.pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
    
}
