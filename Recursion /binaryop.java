public class binaryop{
    public static int BSOP(int a[],int key,int start,int end){
        
        //base case
        if(start>end){
            return -1;

        }
        int mid = start + (end - start) / 2;
        //if founded in mid line
        if(a[mid]==key){
            return mid;
        }
        //if founded in left
        if(key<a[mid]){
            return BSOP(a,key,start,mid-1);
        }
        // Target is on the right side
        return BSOP(a,key,mid+1,end);

    }
    public static void main(String arg[]){
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        int key=2;
        System.out.print(BSOP(arr,key,0,arr.length-1)+"founded");
    }
}