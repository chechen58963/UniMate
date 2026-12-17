import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double[] arr = new double[n];

        for(int i = 0; i < n; i++)arr[i] = sc.nextDouble();

        for(int i = 1; i < n; i++)arr[0] += arr[i];

        System.out.printf("%.1f\n", arr[0]/n);
        if(arr[0]/n >= 4.0)System.out.print("Perfect");
        else if(arr[0]/n >= 3.0)System.out.print("Good");
        else System.out.print("Poor");
    }
}