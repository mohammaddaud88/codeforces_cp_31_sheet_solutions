package contest;
import java.util.*;
public class className {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();
        for(int i=0;i<cases;i++){
            int n = sc.nextInt();
            int h = sc.nextInt();
            int l = sc.nextInt();
            int [][] arr = new int[h][l];
            for(int [] ar: arr){
                Arrays.fill(ar, 0);
            }

            for(int j=0;j<h;j++){
                for(int k=0;k<l;k++){
                    int val = sc.nextInt();
                    arr[j][k] = val;
                }
            }

            


        }
        sc.close();
    }
}
