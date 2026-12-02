
import java.util.Scanner;

enum Result {
PASS, FAIL, ABSENT
}

class Student {
String USN;
String Name;
Integer Marks;  
Result ResultStatus;

Student(String usn, String name, Integer marks) {
USN = usn;
Name = name;
Marks = marks;  
calculateResult();
}

void calculateResult() {
int m = Marks;  

if (m == -1) {
ResultStatus = Result.ABSENT;
} 
else if (m >= 40) {
ResultStatus = Result.PASS;
} 
else {
ResultStatus = Result.FAIL;
}
}

void displayResult() {
System.out.println("\n----- EXAMINATION RESULT -----");
System.out.println("USN          : " + USN);
System.out.println("Name         : " + Name);
System.out.println("Marks        : " + Marks);
System.out.println("Result Status: " + ResultStatus);
}
}

public class OnlineExamination {
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.print("Enter USN: ");
String usn = sc.nextLine();

System.out.print("Enter Student Name: ");
String name = sc.nextLine();

System.out.print("Enter Marks (-1 if Absent): ");
int marks = sc.nextInt();

Integer m = marks;

Student s = new Student(usn, name, m);

s.displayResult();

sc.close();
}
}
