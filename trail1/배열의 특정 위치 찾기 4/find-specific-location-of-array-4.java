import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr1 = new double[10];
        double cnt=0;
        for(int i = 0; i < 10; i++){
            double a = sc.nextDouble();
            if(a == 0)break;
            arr1[i] = a;
            cnt++;
        }
        for(int i = 0; i < 9-cnt; i++){
            int x = sc.nextInt();
        }
        double sum = 0;
        double cnt2=0;
        for(int j = 0; j < cnt; j++){
            if(arr1[j]%2==0){
                cnt2++;
                sum += arr1[j];
            }
        }
        
        double mean = sum/cnt;
        System.out.printf("%.0f %.0f", cnt2, sum);
    }
}