public class Introduction {
    public static void main(String[] args) {
        String name = "Trần Hoài Nam";
        String msv = "24020247";
        String myClass = "QH-2024-I/CQ-I-IT4";
        String userName = "nabu3112";
        String email = "24020247@vnu.edu.vn";
        System.out.println(name + '\t' + msv + '\t' + myClass + '\t' + userName + '\t' + email);
        for(int i = 9 ; i >= 1 ; i--) {
            System.out.println(i + " bottle of beer on the wall, " + i + " bottle of beer. ");
            System.out.println("Take one down, pass it around.");
            if (i == 1) {
                System.out.println("No more bottles of beer on the wall.");
            }
        }
    }
}
