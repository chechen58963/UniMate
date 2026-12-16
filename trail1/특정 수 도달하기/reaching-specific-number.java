import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        for(int i = 0; i < 10; i++)arr[i] = sc.nextInt();

        int cnt=0;
        int sum = 0;
        for(int i = 0; i < 10; i++){
            if(arr[i] >= 250)break;
            sum += arr[i];
            cnt++;
        }
        System.out.printf("%d %.1f", sum, (float)sum/cnt);
    }
}