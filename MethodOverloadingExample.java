class MethodOverloadingExample {

    // Method with two integers
    void add(int a, int b) {
        int sum = a + b;
        System.out.println("Sum of two integers: " + sum);
    }

    // Method with three integers
    void add(int a, int b, int c) {
        int sum = a + b + c;
        System.out.println("Sum of three integers: " + sum);
    }

    // Method with two double values
    void add(double a, double b) {
        double sum = a + b;
        System.out.println("Sum of two double numbers: " + sum);
    }

    public static void main(String[] args) {

        MethodOverloadingExample obj = new MethodOverloadingExample();

        obj.add(10, 20);        // calling method with 2 integers
        obj.add(10, 20, 30);    // calling method with 3 integers
        obj.add(5.5, 4.5);      // calling method with double values
    }
}