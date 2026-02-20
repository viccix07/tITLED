public class Namey {
    public static void main(String[] args) {
        StepCounter user1= new StepCounter();
        StepCounter user2 = new StepCounter();
        user1.walk(13);
        user2.walk(64);
        user1.walk(65);
        user1.walk(34);
        user2.walk(64);
        user2.walk(38);
        user2.walk(46);
        System.out.println("User1: " + user1.totalStepsAllUsers);
        System.out.println("User2: " + user2.totalStepsAllUsers);
    }
}
