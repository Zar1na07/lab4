public class MathTool {
    public static long factorialRecursion(int n){
        if(n==0)return 1;
        return n*factorialRecursion(n-1);
    }
    public static long factorialIterative(int n){
        if(n==0)return 1;
        long result=1;
        for(int i=1;i<=n;i++){
            result=result*i;
        }
        return result;
    }
}