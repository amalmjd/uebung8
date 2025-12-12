package h1;

public class H1_main {
    public static void main(String[] args) {

        Bruch b1 = new Bruch(25,5);
        b1.shorten(); // → 5/1

        Bruch b2 = new Bruch(15,9);
        Bruch b3 = new Bruch(5,3);

        System.out.println(b3.hasSameValueAs(b2)); // true
    }
}
