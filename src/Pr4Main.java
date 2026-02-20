public class Pr4Main {
    public static void main(String[] args) {

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        for(int i=0;i<1000000;i++){
            MathTool.factorialRecursion(20);
        }
        stopWatch.stop();
        long recursiontime= stopWatch.gettime();

        stopWatch.start();
        for(int i=0;i<1000000;i++){
            MathTool.factorialIterative(20);
        }
        stopWatch.stop();
        long iterativetime= stopWatch.gettime();
        System.out.println("Iterative time: "+iterativetime);
        System.out.println("Recursion time: "+recursiontime);
    }
}