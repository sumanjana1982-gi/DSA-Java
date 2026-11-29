public class fo{
    public static int fo(int arr[],int key,int i){
        if(arr[i]==key){
            return i;
        }
        return fo(arr,key,i+1);

    }
    public static void main (String arg[]){
        int arr[]={1,5,7,9,5,6,3,8};
        int key=5;
        System.out.print(" First occurence at : "+fo(arr,key,0));
    }
}   