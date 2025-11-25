package isDivisible;

//Write a method that returns whether a is divisible by b.
//
//Your method signature should be
//
//public boolean isDivisible(int a, int b)

public class IsDivisible {
    public static void main(String[] args){
        IsDivisible checker = new IsDivisible();
        int a = 5;
        int b = 10;
        boolean result = checker.isDivisible(a,b);
        System.out.println(result);
    }
    public boolean isDivisible(int a, int b) {
        if (a % b == 0) {
            return true;
        } else {
            return false;
        }
    }
}
