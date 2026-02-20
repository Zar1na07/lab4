public class StepCounter {
    private int individualSteps=0;
    private static int totalStepsAllUsers=0;

    public void walk(int steps){
        individualSteps+=steps;
        totalStepsAllUsers+=steps;
    }
    public int getindividualSteps(){
        return individualSteps;
    }
    public static int gettotalStepsAllUsers(){
        return totalStepsAllUsers;
    }
    public static int getresetGlobalsteps(){
        return totalStepsAllUsers=0;
    }

}