import java.util.Scanner;
interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType,
                   int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    private double charge;

    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    public void calculateCharge() {
        if (parkingHours <= 2) {
            charge = parkingHours * 20;
        } else {
            charge = 2 * 20 + (parkingHours - 2) * 10;
        }
    }

    public void displayParkingDetails() {
        System.out.println("\nVehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + charge);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    private double charge;

    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    public void calculateCharge() {
        if (parkingHours <= 2) {
            charge = parkingHours * 50;
        } else {
            charge = 2 * 50 + (parkingHours - 2) * 30;
        }
    }

    public void displayParkingDetails() {
        System.out.println("\nVehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + charge);
    }
}

class Main {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Vehicle Number :");
        String number = sc.nextLine();
        
        System.out.print("Enter Vehicle Type :");
        int type = sc.nextInt();
        
        System.out.print("Enter Parking Hours :");
        int hours = sc.nextInt();
        
        
        ParkingCharge p;

        p = new TwoWheeler(number, hours);
        p.calculateCharge();
        p.displayParkingDetails();

        p = new FourWheeler(number, hours);
        p.calculateCharge();
        p.displayParkingDetails();
    }
}