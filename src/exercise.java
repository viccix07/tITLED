import java.util.Scanner;
public class exercise {
    public static void main() {
        System.out.println("What is your name ?");
        Scanner k = new Scanner (System.in);
        String name = k.nextLine();
        System.out.println("What is your mood");
        String sub = k.nextLine();
        System.out.println("Hi, " + name);
        System.out.println("Today you feel " + sub +"!");
    }
}
