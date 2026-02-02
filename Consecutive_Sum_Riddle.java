import java.util.Scanner;

public class Consecutive_Sum_Riddle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tst=1;tst <= t;tst++){
            String in = sc.next();
            long num = Long.parseLong(in);
            long left= -1 * (num - 1);
            long right = num;
            System.out.println(left+" "+right);
            
        }
    }
}
