import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];

        for(int i = 0; i < 10; i++) arr[i] = sc.nextDouble();
        double sum1=0;
        double sum2=0;
        for(int i = 0; i < 10; i++){
            if(i%2!=0) sum1 += arr[i];
            if(i==2 || i==5 || i==8) sum2 += arr[i];
        }
        System.out.printf("%.0f %.1f", sum1, sum2/3);
    }
}