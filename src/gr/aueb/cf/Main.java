package gr.aueb.cf;

public class Main {

    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int sum = 0;

        sum = addition(a, b);
        System.out.println(sum);
    }

    public static int addition(int a, int b) {
        int result = a + b;
        return result;
    }
}
