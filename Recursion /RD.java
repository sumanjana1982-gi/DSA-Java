public class RD{
    public static String RD(String str,int i,boolean[]map){
        //base case
        if(i==str.length()){
            return "";

        }
        char curr=str.charAt(i);
        // check if exists
        if (map[curr - 'a'] == true){
            return RD(str,i+1,map);
        }
        //mark as visited 
        map[curr-'a']=true;
        return curr+ RD(str,i+1,map);   
    }
    public static void main(String arg[]){
        String str="suumaaannns";
        boolean[] map=new boolean[26];
        System.out.print(RD(str,0,map));
    }
}