public class Book{

  int id;
  String title;
  boolean isIssued;

  public Book(int id,String title){
    this.id=id;
    this.title=title;
    this.isIssued=false;
  }

  public void displayBook(){
    System.out.println("Book ID"+ id + "Title"+ title+ "issued"+ isIssued);
  }

}