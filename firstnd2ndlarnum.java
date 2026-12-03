import java.util.*;
public class firstnd2ndlarnum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr = new long[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        long firstnum = Long.MIN_VALUE;
        long secondnum = Long.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > firstnum) {
                secondnum = firstnum;
                firstnum = arr[i];
            } else if (arr[i] > secondnum && arr[i] != firstnum) {
                secondnum = arr[i];
            }
        }

        if (secondnum == Long.MIN_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(secondnum);
        }

        sc.close();
    }
}