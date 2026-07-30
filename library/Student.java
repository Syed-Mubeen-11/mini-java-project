package library;

public class Student {
    private String name;
    private int rollno;
    private int issued_books;

    public Student(String name,int rollno, int issued_books){
        this.name= name;
        this.rollno = rollno;
        this.issued_books = issued_books;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public int getIssued_books() {
        return issued_books;
    }

    public void setIssued_books(int issued_books) {
        this.issued_books = issued_books;
    }

}
