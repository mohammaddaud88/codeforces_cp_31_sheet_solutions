import java.util.*;

public class doremysPaint{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        while(tc-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }


            Map<Integer,Integer> map = new HashMap<>();
            for(int i=0;i<n;i++){
                map.put(arr[i],map.getOrDefault(arr[i],0)+ 1);
            }

            if(map.size() >= 3){
                System.out.println("no");
            }else{
                int low = Integer.MAX_VALUE;
                int high = Integer.MIN_VALUE;
                for(int v: map.values()){
                    low = Math.min(low, v);
                    high = Math.max(v, high);
                }
                
                if(low == high){
                    System.out.println("yes");
                }else if(n % 2 == 1 && high - low == 1){
                    System.out.println("yes");
                }else{
                    System.out.println("no");
                }

            }
        }
    }
}