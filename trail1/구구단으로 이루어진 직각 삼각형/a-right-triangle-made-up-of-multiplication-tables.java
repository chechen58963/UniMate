import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            for(int j = 1; j <= n; j++){
                System.out.printf("%d * %d = %d", i+1, j, (i+1)*j);
                if(j != n - i)System.out.print(" / ");
                else{
                    System.out.println();
                    break;
                }
            }
        }
    }
}