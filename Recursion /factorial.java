public class factorial{
    public static int fact(int n){
        if(n==1){// base case
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String arg[]){
        long result=fact(5);
        System.out.print(result);
    }
}// end
