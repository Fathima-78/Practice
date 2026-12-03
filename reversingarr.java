import java.util.*;
public class reversingarr {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];

    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
    }
    int left=0;
    int rit=n-1;
    while(left<rit){
        int temp=arr[left];
        arr[left]=arr[rit];
        arr[rit]=temp;

        left++;
        rit--;
    }
    for(int i=0;i<n;i++){
        System.out.println("reversed array :"+arr[i]);
    }
   } 
}
