package phase2;

public class FactorialRecursion{
    public static int factorial(int n ){
        // the base class would be
        if(n<=1){
            return 1;
        }
        return n*factorial(n-1);
        
    }

    public static void main(String[] args) {
        System.out.println(factorial(0));
        System.out.println(factorial(1));
        System.out.println(factorial(5));
        System.out.println(factorial(7));
    }
}