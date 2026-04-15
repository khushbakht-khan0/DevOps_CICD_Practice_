public class Main {

    public static void main(String[] args) {

        System.out.println("===== Jenkins Java Build Started =====");

        int a = 15;
        int b = 25;

        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);

        int sum = add(a, b);
        int multiply = multiply(a, b);

        System.out.println("Sum = " + sum);
        System.out.println("Multiplication = " + multiply);

        if (sum > 30) {
            System.out.println("Sum is greater than 30");
        } else {
            System.out.println("Sum is less or equal to 30");
        }

        System.out.println("===== Program Finished Successfully =====");
    }

    // Method to add numbers
    public static int add(int x, int y) {
        return x + y;
    }

    // Method to multiply numbers
    public static int multiply(int x, int y) {
        return x * y;
    }
}
