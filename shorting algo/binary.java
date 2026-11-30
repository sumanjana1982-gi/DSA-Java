public class binary{
    public static int BS(int a[],int key){
        int start=0;int end=a.length;
        while(start<end){
             int mid = start + (end - start) / 2;
             if(a[mid]==key){
                return mid;
             }
             if(a[mid]<key){
                start=mid+1;
             }
             else{
                end=mid-1;
             }
        }
        return -1;
    }
    public static void main(String arg[]){
        int a[]={1,2,3,4,5,6,7,8,9};
        int key=5;
        System.out.print("founded at index-->> " +BS(a,key));
     
    }
}