public class lo{
    public static int LO(int arr[],int key,int i){
        //base case
        if(i==arr.length){
            return -1;
        }
        int isFound=LO(arr,key,i+1);
        if(isFound!=-1){
            return isFound;
        }
        if(arr[i]==key){
            return i;
        }
        return isFound;
    }
    public static void main(String arg[]){
        int arr[]={1,2,4,5,6,4,6,7,4,9};
        int key=4;
        System.out.print("last occurence at: "+LO(arr,key,0));
    }
}
