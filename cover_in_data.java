import java.util.*;

public class cover_in_data {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        for (int i = 0; i < tc; i++) {
            int n = sc.nextInt();
            String str = sc.next();
            int curr = 0;
            int ans = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == '.') {
                    curr++;
                } else {
                    if (curr == 1)
                        ans += 1;
                    if (curr == 2)
                        ans += 2;
                    if (curr >= 3) {
                        ans = 2;
                        break;
                    }
                    curr = 0;
                }

            }
            if (curr == 1)  
                ans += 1;
            if (curr == 2)
                ans += 2;
            if (curr >= 3) {
                ans = 2;
            }
            System.out.println(ans);
        }
    }
}
