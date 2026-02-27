import java.util.Scanner;

class DivisibleBy24
 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 24 == 0) {
            System.out.println("The number is divisible by 24.");
        } else {
            System.out.println("The number is NOT divisible by 24.");
        }

        sc.close();
    }
}