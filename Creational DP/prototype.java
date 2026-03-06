public interface BP extends Cloneable{
    BP clone();
}
public class Book implements BP{
    private String title;
    private String author;
    private double price;

    public Book(String title,String author,double price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
    public BP clobe(){
        return new(this.title,this.author,this.price)
    }
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', price=" + price + "}";
    }


public class ProtoTyprBook {
    public static void main(String[] args) {
        Book baseBook = new Book("DAbabasae","JIm",453);


        Book b1 = (Book) baseBook.clone();
        b1= new Book("java","khan",9999);

        Book b2 = (Book) baseBook.clone();
        b2= new Book("java","khan",9999);

        System.out.println("Original Prototype: " +baseBook);
        System.out.println("Book1 :" +b1);
        System.out.println("Book2 :" +b2);



    }
}
}

{
    
}
