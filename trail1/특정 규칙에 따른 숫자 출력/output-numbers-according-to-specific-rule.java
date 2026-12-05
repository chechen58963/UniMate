import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt=1;
        for(int i = n; i > 0; i--){
            for(int j = n; j > i; j--){
                System.out.print("  ");
            }
            for(int j = i; j > 0; j--){
                System.out.printf("%d ", cnt);
                cnt++;
                if(cnt == 10)cnt=1;
            }
            System.out.println();
        }
    }
}