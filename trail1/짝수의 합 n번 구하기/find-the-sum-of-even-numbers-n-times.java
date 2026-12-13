import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int sum=0;
            if(a%2!=0)a++;
            for(int j = a; j <= b;){
                sum += j;
                j += 2;
            }
            System.out.println(sum);
        }
    }
}