public class PartA {
    static double calculateBill(int units) {
        if (units <= 100) {
            return 0.0;
        } else if (units <= 200) {
            return (units - 100) * 2.25;
        } else if (units <= 400) {
            return (100 * 2.25) + (units - 200) * 4.50;
        } else {
            return (100 * 2.25) + (200 * 4.50) + (units - 400) * 6.00;
        }
    }

    static void printBill(int units) {
        if (units < 0) {
            System.out.println(units + " units -> Invalid reading");
        } else {
            System.out.println(units + " units -> Rs " + calculateBill(units));
        }
    }

    public static void main(String[] args) {
        printBill(80);
        printBill(150);
        printBill(350);
        printBill(500);
        printBill(-20);
    }
}