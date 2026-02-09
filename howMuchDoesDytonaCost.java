import java.util.*;

public class howMuchDoesDytonaCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            Set<Integer> set = new HashSet<>();
            for(int i=0;i<n;i++){
                set.add(sc.nextInt());
            }
            if(set.contains(k)){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
    }
}
