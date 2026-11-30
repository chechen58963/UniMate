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
                    System.out.print(i);
                else
                    System.out.print(n - i+1);
            }
            System.out.println();
        }
    }
}