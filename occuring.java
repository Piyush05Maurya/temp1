package Question;
import java.util.*;
public class occuring {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int n = in.nextInt();
        int t = in.nextInt();
        int count =0;
        int a=0;
        while(n>0){
            int rem=n%10;
            if(rem==t){
                count++;
            }
            n=n/10;

        }
        System.out.println(count);
    }
}
