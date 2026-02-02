import java.util.Arrays;
import java.util.Scanner;

public class Halloumi_Boxes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        for(int i=0;i<tc;i++){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int [] arr = new int[n];
            for(int j=0;j<n;j++){
                arr[j]= sc.nextInt();
            }
            int [] copy = Arrays.copyOf(arr, n);
            Arrays.sort(copy);
            if(Arrays.equals(copy, arr) ||  k > 1){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
    }
}
