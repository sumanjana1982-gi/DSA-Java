public class pow{
    public static int POW(int x, int n){
        //base case
        if(n==1){
            return x;
        }
        int result=x*POW(x,n-1);
        return result;
    }
    public static void main(String arg[]){
        int x=2;
        int n=4;
        System.out.print("Result is :"+POW(x,n));
    } 
}