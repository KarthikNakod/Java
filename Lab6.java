import java.util.Scanner;

class Main{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.print("Enter email 1 :");
String e1 = sc.nextLine();

System.out.println("Length of email adress is :"+e1.length());

int i = e1.indexOf('@');
if(i!=-1){
System.out.println("Username :"+e1.substring(0, i));
}
else{
System.out.println("Invalid Email");
}

System.out.println("Domain of Email :"+e1.substring(i+1));
String domain = e1.substring(i+1);

if(domain.equalsIgnoreCase("bmsce.ac.in")){
System.out.println("Email belongs to the institution");
}
else{
System.out.println("Email does not belongs to the institution");
}

System.out.println("Lowercase email :"+e1.toLowerCase());

System.out.print("Enter student reg number :");
String reg = sc.nextLine();

if(e1.startsWith(reg)){
System.out.println("Email starts with reg no");
}
else{
System.out.println("Email does not starts with reg no");
}

if(e1.endsWith("bmsce.ac.in")){
System.out.println("Email address ends with valid domain");
}
else{
System.out.println("Email ends with invalid domain");
}

String e2 = e1.replace("bmsce.ac.in", "cse.bmsce.ac.in");
System.out.println("Updated email :"+e2);

System.out.print("Enter seq to check in email :");
String seq = sc.nextLine();
if(e2.contains(seq)){
System.out.println("Seq contains in email");
}
else{
System.out.println("Seq not found in email");
}

System.out.print("Enter email to remove trailing spaces :");
String e3 = sc.nextLine();
System.out.println("After trailing spaces :"+e3.trim());

System.out.print("Enter new email to compare :");
String e4 = sc.nextLine();

if(e1.equalsIgnoreCase(e4)){
System.out.println("Email are identical");
}
else{
System.out.println("Email are non identical");
}

}
}
