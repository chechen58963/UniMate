import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt1= 1;
        int cnt2 = n;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(j % 2 != 0)
                    System.out.print(cnt1);
                else
                    System.out.print(cnt2);
            }
            cnt1++;
            if(cnt1==n+1)
                cnt1=1;
            cnt2--;
                if(cnt2 == 0)
                cnt2=n;
            System.out.println();
        }
    }
}