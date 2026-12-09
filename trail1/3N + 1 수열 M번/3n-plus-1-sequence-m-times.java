import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        for(int i = 0; i < n; i++){
            int m = sc.nextInt();
            int cnt=0;
            for(int j = m; j > 1;){
                if(j%2 == 0)
                    j /= 2;
                else
                    j = j*3 + 1;
                cnt++;
            }
            System.out.println(cnt);
        }
    }
}