public class RollLoadedDie {
    public static void main(String[] args) {
        int side = (int)(Math.random() * 8) + 1;
        if (side <= 5) {
            System.out.println(side);
        } else  {
            System.out.println(6);
        }
    }
}
