import java.util.*;

// Class to store ticket details
class Ticket {

    String name;
    String location;
    String time;

    // Constructor
    Ticket(String name, String location, String time){
        this.name = name;
        this.location = location;
        this.time = time;
    }
}

// Class to store booking details
class Booking {

    int bookingId;
    String customerName;
    String ticketName;
    String time;

    // Constructor
    Booking(int bookingId, String customerName, String ticketName, String time){
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.ticketName = ticketName;
        this.time = time;
    }
}

public class QueuePassSystem {

    static Scanner sc = new Scanner(System.in);

    // -------------------------------------------------
    // ARRAY (DSA)
    // Used to store ticket categories
    // -------------------------------------------------
    static String[] categories = {
            "Movie Ticket",
            "Bus Ticket",
            "Train Ticket",
            "Concert Ticket",
            "Sports Match",
            "Ferry Cruise"
    };

    // -------------------------------------------------
    // LINKED LIST (DSA)
    // Used to store available ticket options
    // -------------------------------------------------
    static LinkedList<Ticket> ticketList = new LinkedList<>();


    // -------------------------------------------------
    // LINKED LIST (DSA)
    // Used to store all bookings
    // -------------------------------------------------
    static LinkedList<Booking> bookings = new LinkedList<>();


    public static void main(String[] args) {

        // Load sample tickets
        loadTickets();

        System.out.println("===== QueuePass Ticket Booking System =====");

        System.out.print("Enter your name: ");
        String user = sc.nextLine();

        int choice;

        do{

            System.out.println("\n--- Ticket Categories ---");

            // Display categories using ARRAY
            for(int i=0;i<categories.length;i++){

                System.out.println((i+1)+". "+categories[i]);

            }

            System.out.println("7. View Bookings");
            System.out.println("6. Exit");

            System.out.print("Select option: ");
            choice = sc.nextInt();

            // If user selects category
            if(choice>=1 && choice<=6){

                showTickets(user);

            }

            // View all bookings
            else if(choice==7){

                showBookings();

            }

        }while(choice!=6);

        System.out.println("Thank you for using QueuePass!");

    }


    // -------------------------------------------------
    // Function to add sample ticket data
    // -------------------------------------------------
    static void loadTickets(){

        ticketList.add(new Ticket(
                "Kingdom Movie",
                "PVR Cinemas",
                "5:00 PM"
        ));

        ticketList.add(new Ticket(
                "Hyderabad to Bangalore Bus",
                "MGBS Bus Station",
                "7:00 PM"
        ));

        ticketList.add(new Ticket(
                "Rajdhani Express",
                "Secunderabad Station",
                "6:00 PM"
        ));

        ticketList.add(new Ticket(
                "AR Rahman Concert",
                "Hitex Exhibition Center",
                "7:30 PM"
        ));

        ticketList.add(new Ticket(
                "IPL Cricket Match",
                "Rajiv Gandhi Stadium",
                "8:00 PM"
        ));

        ticketList.add(new Ticket(
                "Hussain Sagar Cruise",
                "Tank Bund Jetty",
                "5:30 PM"
        ));

    }


    // -------------------------------------------------
    // Show available tickets
    // -------------------------------------------------
    static void showTickets(String user){

        System.out.println("\nAvailable Tickets:");

        int index = 1;

        // Traversing LinkedList
        for(Ticket t : ticketList){

            System.out.println(index+". "
                    +t.name
                    +" | Location: "
                    +t.location
                    +" | Time: "
                    +t.time);

            index++;

        }

        System.out.print("Select ticket number: ");
        int ticketChoice = sc.nextInt();

        Ticket selectedTicket = ticketList.get(ticketChoice-1);

        // Call booking function
        bookTicket(user, selectedTicket);

    }


    // -------------------------------------------------
    // Booking Function
    // -------------------------------------------------
    static void bookTicket(String user, Ticket ticket){

        // Generate booking ID
        int bookingId = bookings.size()+1;

        Booking newBooking = new Booking(
                bookingId,
                user,
                ticket.name,
                ticket.time
        );

        // Add booking to LinkedList
        bookings.add(newBooking);

        System.out.println("\nBooking Successful!");
        System.out.println("Booking ID: "+bookingId);
        System.out.println("Customer: "+user);
        System.out.println("Ticket: "+ticket.name);
        System.out.println("Time: "+ticket.time);

    }


    // -------------------------------------------------
    // Display all bookings
    // -------------------------------------------------
    static void showBookings(){

        System.out.println("\n--- All Bookings ---");

        // Check if LinkedList is empty
        if(bookings.isEmpty()){

            System.out.println("No bookings yet.");

            return;
        }

        // Traverse LinkedList
        for(Booking b : bookings){

            System.out.println(
                    "Booking ID: "+b.bookingId
                    +" | Name: "+b.customerName
                    +" | Ticket: "+b.ticketName
                    +" | Time: "+b.time
            );

        }

    }

}