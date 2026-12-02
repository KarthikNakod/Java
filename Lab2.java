class Book{
int book_id;
String book_title;
String book_author;
double price;
static int totalBooks = 0;

Book(int book_id, String book_title, String book_author, double price){
System.out.println("Book Id :"+book_id);
this.book_id = book_id; 
this.book_title = book_title;
this.book_author = book_author;
this.price = price;
totalBooks ++;
System.out.println("");
}


void display(){
System.out.println("Book Id :"+book_id);
System.out.println("Book Title :"+book_title);
System.out.println("Book Author :"+book_author);
System.out.println("Book price :"+price);
System.out.println("");

}

void search(int Book_id){
if(Book_id == book_id)
System.out.println("Book found\n");
else 
System.out.println("Book not found\n");
}

void search1(String title){
if(title == book_title)
System.out.println("Book "+title+" found");
else
System.out.println("Book "+title+" not found");
}

Book costlier_Book(Book b){
if(this.price>b.price)
return this;
else
return b;
} 
}

class Books{
public static void main(String[] args){
Book B1 = new Book(411, "Atomic Habits", "James Clear", 450.0);
Book B2 = new Book(108, "Ikigai", "Shafi", 600.0);
Book B3 = new Book(816, "Python", "Geeks", 300.0);

System.out.println("Book info:");

B1.display();
B2.display();
B3.display();
System.out.println("");
System.out.println("Searching :");
B1.search(108);
B2.search1("James Clear");

Book costlier = B2.costlier_Book(B3);
System.out.println("Costlier book details :");
costlier.display();

System.out.println("Total Books Added :"+Book.totalBooks);
}
}




