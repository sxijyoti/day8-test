import java.util.Objects;

//b1
class Customer{
    private final String name;
    private final String phone;

    public Customer(String n, String p) {
        if (p ==null || p.length()!= 10) {
            throw new IllegalArgumentException("Phone must have 10 digits");
        }
        this.name =n;
        this.phone =p;
    }
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this ==o) return true;
        if (!(o instanceof Customer c)) return false;
        return Objects.equals(this.phone,c.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }
}

//b2
abstract class Ticket {
    private final int s;
    private final Customer c;

    public Ticket(int s, Customer c) {
        this.s =s;
        this.c =c;
    }
    public int getSeatNumber() {
        return s;
    }

    public Customer getCustomer() {
        return c;
    }

    public abstract double price();
    public abstract String type();

    @Override
    public String toString() {
        return "Seat " + s + " | " + type() + " | Rs " + price() + " | " + c.getName();
    }
}

class RegularTicket extends Ticket {
    public RegularTicket(int s, Customer c) {
        super(s,c);
    }

    @Override
    public double price() {
        return 150.0;
    }

    @Override
    public String type() {
        return "Regular";
    }
}

class PremiumTicket extends Ticket {
    public PremiumTicket(int s, Customer c) {
        super(s,c);
    }

    @Override
    public double price() {
        return 250.0;
    }

    @Override
    public String type() {
        return "Premium";
    }
}

class ReclinerTicket extends Ticket {
    public ReclinerTicket(int s, Customer c) {
        super(s,c);
    }

    @Override
    public double price() {
        return 400.0;
    }

    @Override
    public String type() {
        return "Recliner";
    }
}

// b3
interface Discountable {
    double discountPercent();

    default double applyDiscount(double p) {
        return p - (p * discountPercent() / 100.0);
    }
}

class StudentTicket extends RegularTicket implements Discountable {
    public StudentTicket(int s, Customer c) {
        super(s,c);
    }

    @Override
    public double discountPercent() {
        return 20.0;
    }

    @Override
    public String type() {
        return "Student";
    }

    @Override
    public double price() {
        return applyDiscount(super.price());
    }
}

// b4
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String m) {
        super(m);
    }
}

class InvalidSeatException extends RuntimeException {
    public InvalidSeatException(String m) {
        super(m);
    }
}

class Show {
    private final String name;
    private final Ticket[] seats =new Ticket[10];

    public Show(String name) {
        this.name =name;
    }

    public String getName() {
        return name;
    }

    public void book(Ticket t) throws SeatAlreadyBookedException {
        int s =t.getSeatNumber();
        if (s < 1 || s > seats.length) {
            throw new InvalidSeatException("Seat " + s + " does not exist");
        }
        int i =s - 1;
        if (seats[i]!= null) {
            throw new SeatAlreadyBookedException("Seat " + s + " is already booked");
        }
        seats[i] =t;
        System.out.println("Booked: " + t);
    }

    public int availableSeats() {
        int left =0;
        for (Ticket t : seats) {
            if (t ==null) left++;
        }
        return left;
    }

    public double totalCollection() {
        double sum =0.0;
        for (Ticket t : seats) {
            if (t!= null) sum += t.price();
        }
        return sum;
    }

    public int ticketsFor(Customer c) {
        int cnt =0;
        for (Ticket t : seats) {
            if (t!= null && t.getCustomer().equals(c)) cnt++;
        }
        return cnt;
    }
}

// b5
public class BookingApp {
    static void tryBooking(Show show, Ticket t) {
        try {
            show.book(t);
        } catch (SeatAlreadyBookedException | InvalidSeatException e) {
            System.out.println("Booking failed: " + e.getMessage());
        } finally {
            System.out.println("Seats left: " + show.availableSeats());
        }
    }

    public static void main(String[] args) {
        Customer asha =new Customer("Asha", "9876500001");
        Customer ashaAgain =new Customer("Asha", "9876500001");
        Customer ravi =new Customer("Ravi", "9876500002");
        Customer meena =new Customer("Meena", "9876500003");

        System.out.println("asha == ashaAgain: " + (asha ==ashaAgain));
        System.out.println("asha.equals(ashaAgain): " + asha.equals(ashaAgain));

        Show show =new Show("Night Show");
        tryBooking(show, new RegularTicket(1, ravi));
        tryBooking(show, new PremiumTicket(2, asha));
        tryBooking(show, new ReclinerTicket(3, ashaAgain));
        tryBooking(show, new StudentTicket(4, meena));
        tryBooking(show, new PremiumTicket(2, meena));
        tryBooking(show, new RegularTicket(15, ravi));

        System.out.println("Total collection: Rs " + show.totalCollection());
        System.out.println("Asha's tickets: "
                + show.ticketsFor(new Customer("Asha", "9876500001")));

        try {
            new Customer("Ravi", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid customer: " + e.getMessage());
        }
    }
}