import java.util.Scanner;
public class Java11 {
    public static void main() {
        System.out.println("Your name ?");
        Scanner k = new Scanner (System.in);
        String name = k.nextLine();
        System.out.println("Courses count ?");
        String num = k.nextLine();
        System.out.println("Favorite ?");
        String fav = k.nextLine();
        System.out.println("Hi, " + name);
        System.out.println("Today you feel" + fav +"!");
    }
}
