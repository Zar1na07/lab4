public class CounterMain {

    public static void main(String[] args) {

        StepCounter person1 = new StepCounter();
        StepCounter person2 = new StepCounter();

        person1.walk(3500);
        person2.walk(8000);

        System.out.println("User A steps: " + person1.getindividualSteps());
        System.out.println("User B steps: " + person2.getindividualSteps());

        System.out.println("Total steps: "
                + StepCounter.gettotalStepsAllUsers());
        StepCounter.getresetGlobalsteps();

        System.out.println("Total after reset: "
                + StepCounter.gettotalStepsAllUsers());
    }
}