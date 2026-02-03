package Searching;

public class LinearSearchString {
    public static void main(String[] args) {
        String name="piyush";
        char target='p';
        System.out.println(search(name,target));
    }
    static boolean search(String str, char tarr){
        if(str.length()==0) return false;
        // for(int i=0;i<str.length();i++){
        //     if(tarr==str.charAt(i)) return true;
        // }
        for(char ch: str.toCharArray()){       //for each loop
            if(ch==tarr) return true;
        }
        return false;
    }
}
