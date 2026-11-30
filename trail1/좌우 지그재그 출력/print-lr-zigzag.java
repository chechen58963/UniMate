import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt1=1;
        int cnt2 = n*2;

        for(int i = 1; i <= n; i++){
            for(int j = 0; j < n; j++){
                if(i % 2 != 0){
                    System.out.printf("%d ", n*(i-1) + j + 1);
                    cnt1++;
                }
                else
                    System.out.printf("%d ", n*i - j);
            }
            System.out.println();
        }
    }
}