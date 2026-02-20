public class test4 {
    public static void main(String[] args) {
        MathTool tool = new MathTool();
        StopWatch stopWatch = new StopWatch();
        int a = 20;
        stopWatch.start();
        System.out.println("Recursive: ");
        for (int i = 0; i<1000000; i++) {
            tool.factorialRecursive(a);
        }
        stopWatch.stop();
        System.out.println(stopWatch.getElapsedTime());
        stopWatch.start();
        System.out.println("Iterative: ");
        for (int i = 0; i<1000000; i++) {
            tool.factorialiterative(a);
        }
        stopWatch.stop();
        System.out.println(stopWatch.getElapsedTime());
    }
}
