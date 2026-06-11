public class Operators {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // Logical Operators
        boolean x = true;
        boolean y = false;

        System.out.println("x && y : " + (x && y));
        System.out.println("x || y : " + (x || y));
        System.out.println("!x     : " + (!x));

        // Assignment Operators
        int c = 5;

        c += 2;
        System.out.println("c += 2 : " + c);

        c -= 1;
        System.out.println("c -= 1 : " + c);

        c *= 2;
        System.out.println("c *= 2 : " + c);

        c /= 3;
        System.out.println("c /= 3 : " + c);

        c %= 2;
        System.out.println("c %= 2 : " + c);

        // Increment and Decrement
        int d = 5;

        System.out.println("d++ : " + (d++)); // post-increment
        System.out.println("After d++ : " + d);

        System.out.println("++d : " + (++d)); // pre-increment

        System.out.println("d-- : " + (d--)); // post-decrement
        System.out.println("After d-- : " + d);

        System.out.println("--d : " + (--d)); // pre-decrement

        // Bitwise Operators
        int p = 5; // 0101
        int q = 3; // 0011

        System.out.println("p & q : " + (p & q));
        System.out.println("p | q : " + (p | q));
        System.out.println("p ^ q : " + (p ^ q));
        System.out.println("~p    : " + (~p));
        System.out.println("p << 1: " + (p << 1));
        System.out.println("p >> 1: " + (p >> 1));

        // Ternary Operator
        String result = (a > b) ? "a is greater" : "b is greater";
        System.out.println(result);

        // instanceof Operator
        String name = "Java";
        System.out.println(name instanceof String);
    }
}