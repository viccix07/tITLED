public class MathTool {
    public long factorialRecursive(int t) {
        if (t<2) return 1;
        else return t*factorialRecursive(t-1);
    }
    public long l;
    public long factorialiterative(int t) {
        for (int i = t; t>1; t--) {
            l*=t;
        }
        return l;
    }
}
