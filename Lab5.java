import java.util.Scanner;

class SeatAlreadyBookedException extends Exception{
SeatAlreadyBookedException(String msg){
super(msg);
}}

class Reservation{
boolean seats[] = {true, false, false, true, false};
void reserveSeat(int seatNo) throws SeatAlreadyBookedException{
if(seatNo<1 || seatNo>5){
throw new IllegalArgumentException("Invalid Seat Number!");
}
if(seats[seatNo]){
throw new SeatAlreadyBookedException ("Seat is already Booked");
}
seats[seatNo] = true;
System.out.println("Seat "+seatNo+" reserved successfully");
}
}

class RailwayReservation{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
Reservation r = new Reservation();
try{
System.out.print("Enter seat number :");
int seat = sc.nextInt();
r.reserveSeat(seat);
}
catch(SeatAlreadyBookedException e){
System.out.println(e.getMessage());
}
catch(IllegalArgumentException e){
System.out.println(e.getMessage());
}
catch(java.util.InputMismatchException e){
System.out.println("Incorrect input! Enter number");
}
finally{
System.out.println("Transaction Completed");
}
sc.close();
}
}
