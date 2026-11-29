public class optipow{
    public static int POWOP(int a, int n){
        // base case
        if(n==0){
            return 1;
        }
        int half =POWOP(a,n/2);
        if(n%2=0){
            return half*half;
        }
        return a*half*half;
    }
    public static vooid main(String arg[]){
        int a=2;int n=5;
        System.out.print("result is:"+POWOP(a,n));
    }
}