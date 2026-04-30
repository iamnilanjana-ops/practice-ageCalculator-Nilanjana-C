import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = input.nextInt();

        int yearsLeft = 100 - age;

        System.out.println("You have " + yearsLeft + " years until you are 100 years old.");

        input.close();
    }
}
