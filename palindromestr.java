import java.util.*;
public class palindromestr {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int left=0;
        int rit=str.length()-1;
        boolean isPalindrome=true;
        while(left<rit){
            if(str.charAt(left)!=str.charAt(rit)){
                isPalindrome=false;
                break;
            }
            left++;
            rit--;
        }if(isPalindrome)
            {
                System.out.println("The given "+(str)+" is a palindrome");
            }else{
                System.out.println("Not palindrome");
            }

        

    }
}
