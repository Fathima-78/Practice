import java.util.*;
public class reversingstr {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        char[] charstr=str.toCharArray();
        int left=0;
        int rit=charstr.length-1;
        while(left<rit){
            char temp=charstr[left];
            charstr[left]=charstr[rit];
            charstr[rit]=temp;
            left++;
            rit--;
        }
        String reversedstr=new String(charstr);
        System.out.println(reversedstr);
    }
}
