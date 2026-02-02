import java.util.Arrays;
import java.util.Scanner;

public class line_trip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long tc = sc.nextLong();
        for (int i = 0; i < tc; i++) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] stations = new int[n+2];
            stations[0]=0;
            stations[n+1]=x;
            for(int j=1;j<=n;j++){
                stations[j]=sc.nextInt();
            }
            int max = Integer.MIN_VALUE;
            for(int j=1;j<=n;j++){
                max = Math.max(max, Math.abs(stations[j] - stations[j-1]));
            }
            max = Math.max(max, 2 * Math.abs(stations[n+1] - stations[n]) );
            System.out.println(max);
        }
    }
}
