import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i = 1; i <= 9;i++){
            for(int j = b; j >= a;){
                System.out.printf("%d * %d = %d", j, i, j*i);
                j -= 2;
                if(j != a-2)
                System.out.print(" / ");
            }
            System.out.println();
        }
    }
}