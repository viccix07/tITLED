public class StepCounter {
    public int totalStepsAllUsers =0;
    private int individualSteps =0;
    public void walk(int steps) {
        totalStepsAllUsers+=steps;
        individualSteps=+steps;
    }
    public void resetGlobalSteps(){
        totalStepsAllUsers=0;
    }
    public int getIndividualSteps () {
        return individualSteps;
    }
}