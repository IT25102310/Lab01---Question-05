class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int square(int a) {
        return a * a;
    }
}

public class IT25102310Q5 {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        int answer1 = c.square(c.add(c.multiply(3, 4), c.multiply(5, 7)));
        int answer2 = c.add(c.square(c.add(4, 7)), c.square(c.add(8, 3)));

        System.out.println(answer1);
        System.out.println(answer2);
    }
}
