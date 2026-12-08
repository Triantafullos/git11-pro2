package gr.aueb.cf.ch2;

public class Main {

    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int sum = 0;

        sum = addition(a, b);
        System.out.println(sum);

        sum = subtraction(a, b);
        System.out.println(sum);
    }

    public static int addition(int a, int b) {
        return a + b;
    }

    public static int subtraction(int a, int b) {
        return a - b;
    }

        public static int multiplication(int a, int b) {
        return a * b;
    }
}
