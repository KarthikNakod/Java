
class BusReservation {
private int availableSeats = 1;

    
public void bookSeatWithoutSync(String customerName) {
if (availableSeats > 0) {
System.out.println(customerName + " is trying to book the seat.");

try {
Thread.sleep(100);
} 
catch (InterruptedException e) {
Thread.currentThread().interrupt();
return;
}

availableSeats--;
System.out.println(customerName + " successfully booked the seat.");
} 
else {
System.out.println(customerName + ": Seat is not available.");
}
}

    
public synchronized void bookSeatWithSync(String customerName) {
if (availableSeats > 0) {
System.out.println(customerName + " is trying to book the seat.");

try {
Thread.sleep(100);
} 
catch (InterruptedException e) {
Thread.currentThread().interrupt();
return;
}

availableSeats--;
System.out.println(customerName + " successfully booked the seat.");
} 
else {
System.out.println(customerName + ": Seat is not available.");
}
}

public static void main(String[] args) throws InterruptedException {

System.out.println("WITHOUT SYNCHRONIZATION");

BusReservation bus1 = new BusReservation();

Thread t1 = new Thread(() ->
bus1.bookSeatWithoutSync("Customer 1"));

Thread t2 = new Thread(() ->
bus1.bookSeatWithoutSync("Customer 2"));

t1.start();
t2.start();

t1.join();
t2.join();

System.out.println("\nWITH SYNCHRONIZATION");

BusReservation bus2 = new BusReservation();

Thread t3 = new Thread(() ->
bus2.bookSeatWithSync("Customer 1"));

Thread t4 = new Thread(() ->
bus2.bookSeatWithSync("Customer 2"));

t3.start();
t4.start();

t3.join();
t4.join();
}
}
