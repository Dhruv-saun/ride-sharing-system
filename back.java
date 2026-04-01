import java.util.*;

class Ride {

    String driver;
    String destination;
    int seats;
    double fare;

    Ride(String driver, String destination, int seats, double fare) {

        this.driver = driver;
        this.destination = destination;
        this.seats = seats;
        this.fare = fare;
    }

    void display() {

        System.out.println("driver -  " + driver);
        System.out.println("destination -  " + destination);
        System.out.println("seats -  " + seats);
        System.out.println("fare -  Rs " + fare);
        System.out.println("            ");
    }
}

public class back {

    static ArrayList<Ride> rides = new ArrayList<>();

    static void addRide(Scanner sc) {

        System.out.print("enter driver name ");
        String driver = sc.nextLine();

        System.out.print("enter destination");
        String dest = sc.nextLine();

        System.out.print("enter seat");
        int seats = sc.nextInt();

        System.out.print("enter fare ");
        double fare = sc.nextDouble();
        sc.nextLine();

        rides.add(new Ride(driver, dest, seats, fare));

        System.out.println("ride add success");
    }

    static void viewRides() {

        if (rides.isEmpty()) {
            System.out.println("no ride available ");
            return;
        }

        for (int i = 0; i < rides.size(); i++) {

            System.out.println("ride id " + i);
            rides.get(i).display();
        }
    }

    static void bookRide(Scanner sc) {

        viewRides();

        if (rides.isEmpty())
            return;

        System.out.print("enter ride id  ");
        int id = sc.nextInt();

        if (id >= 0 && id < rides.size()) {

            Ride r = rides.get(id);

            if (r.seats > 0) {

                r.seats--;
                System.out.println("ride booked ");
                System.out.println("Pay rs " + r.fare);

            } else {

                System.out.println("no seats available");
            }

        } else {

            System.out.println("invalid ride id");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n Ride sharing menu   ");
            System.out.println("1. Add Ride");
            System.out.println("2. View Rides");
            System.out.println("3. Book Ride");
            System.out.println("4. Exit");

            System.out.print("enter choice ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addRide(sc);
                    break;

                case 2:
                    viewRides();
                    break;

                case 3:
                    bookRide(sc);
                    break;

                case 4:
                    System.out.println("exit ");
                    break;

                default:
                    System.out.println("invalid ");
            }

        } while (choice != 4);

    }
}