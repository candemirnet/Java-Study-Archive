public class Book {
    private String name, author, publisher;
    private int numberOfPage;

    Book(String name, int numberOfPage, String author, String publisher){
        this.name = name;
        if(numberOfPage <1){
            this.numberOfPage = 10;
        }else {
            this.numberOfPage = numberOfPage;
        }
        this.author = author;
        this.publisher = publisher;
    }

    public int getNumberOfPage(){
        return  this.numberOfPage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setNumberOfPage(int size){
        if(size < 1){
            System.out.println("Sayfa sayisi negatif olamaz!");
            this.numberOfPage = 0;
        }else{
            this.numberOfPage = size;
        }

    }


}
