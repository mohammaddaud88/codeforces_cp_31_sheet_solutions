import java.util.Scanner;

public class dontTryToCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();
            String x = sc.next();
            String s = sc.next();
            int count =0;
            boolean ans = false;
            
            String x1 = x + x;
            String x2 = x1 + x1;
            String x3 = x2 + x2;
            String x4 = x3 + x3;
            String x5 = x4 + x4;

            if(x.contains(s)){
                ans = true;
                count = 0;
            }else if(x1.contains(s)){
                ans = true;
                count = 1;
            }else if(x2.contains(s)){
                ans = true;
                count = 2;
            } else if(x3.contains(s)){
                ans = true;
                count = 3;
            }else if(x4.contains(s)){
                ans = true;
                count= 4;
            }else if(x5.contains(s)){
                ans = true;
                count = 5;
            }

            if(ans){
                System.out.println(count);
            }else{
                System.out.println(-1);
            }

        }
    }
}
