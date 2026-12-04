import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i = 2; i <= 8;){
            for(int j = b; j >= a; j--){
                System.out.printf("%d * %d = %d", j, i, j*i);
                if(j != a)System.out.print(" / ");
            }
            System.out.println();
            i += 2;
        }
    }
}