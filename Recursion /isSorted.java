public class issorted{
    public static boolean isSorted(int a[],int i){
        //base case
        if(i==a.length-1){
            return true;
        }
        //if not case
        if(a[i]>a[i+1]){
            return false;

        }
        return isSorted(a,i+1);
    }
    public static void main(String arg[]){
        int a[] = {1, 2, 3, 4, 5};
        isSorted(a,0);
    }
}