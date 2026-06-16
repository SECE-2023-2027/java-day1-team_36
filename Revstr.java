import java.util.Arrays;
import java.util.Scanner;

public class Revstr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String str = sc.nextLine();
        // for(int i  = str.length()-1;i>=0;i--){
        //     System.out.print(str.charAt(i));
        // }
        int n = sc.nextInt();
        int k = 1;
        int[][] arr = new int[n][];
        for(int i = 0;i<n;i++){
           arr[i] = new int[k++];
        }
        System.out.print(Arrays.deepToString(arr));
    }
}
