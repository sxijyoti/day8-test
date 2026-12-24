import java.util.Arrays;

public class PartA2 {
    public static void main(String[] args) {
        int[] marks = {72, 45, 91, 60, 88, 35, 77};
        int h = marks[0];
        int l = marks[0];
        int sum = 0;

        for (int m : marks) {
            if (m > h) {
                h = m;
            }
            if (m < l){ 
                l = m;
            }
            sum += m;
        }

        double avg = (double) sum / marks.length;
        int abv = 0;
        int secondh = Integer.MIN_VALUE;

        for (int m : marks) {
            if (m > avg){ 
            abv++;
            }
            if (m > secondh && m != h) {
                secondh = m;
            }
        }

        for (int i = 0; i < marks.length / 2; i++) {
            int temp = marks[i];
            marks[i] = marks[marks.length - 1 - i];
            marks[marks.length - 1 - i] = temp;
        }

        System.out.println("Highest: " + h);
        System.out.println("Lowest: " + l);
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Above average: " + abv);
        System.out.println("Second highest: " + secondh);
        System.out.println("Reversed: " + Arrays.toString(marks));
    }
}
