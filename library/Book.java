package library;

public class Book {
    private int id;
    private String title;
    private String author;
    private String category;
    private boolean available;

    public Book(int id,String title,String author,String category,boolean available){
        this.id = id;
        this.title = title;
        this.author = author;
        this.category= category;
        this.available= available;
    }

    public void setId(int id){
        this.id =id;
    }

    public int getId(){
        return this.id;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }

    public void setAuthor(String author){
        this.author= author;
    }

    public String getAuthor(){
        return this.author;
    }

    public void setCategory(String category){
        this.category= category;
    }

    public String getCategory(){
        return this.category;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }

    public boolean isAvailable(){
        return this.available;
    }

    @Override
    public String toString(){
        return "\nId : "+id+"\n"+"Title : "+title+"\n"+"Author : "+author+"\n"+"Category :"+category+"\n"+"Availability : "+available;
    }
}
