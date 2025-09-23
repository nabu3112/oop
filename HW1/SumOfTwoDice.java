import org.w3c.dom.ls.LSOutput;

public class SumOfTwoDice {
    public static void main(String[] args) {
        int sides = 6;
        int a = (int)(Math.random() * sides) + 1;
        int b = (int)(Math.random() * sides) + 1;
        System.out.println("Sum = " + (a + b));
    }
}
