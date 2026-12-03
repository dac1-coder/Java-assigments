
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        long y = input.nextLong();
        long min = 1;
        long max = 55108;

        while (min <= max) {
            long mid = (max + min) / 2;
        
            long result = (mid * mid * mid * mid) + mid;

            if (result <= y){
                min = mid + 1;
            }

            if (result > y){
                max = mid - 1;
            }

        }

        long x = min - 1;

        System.out.println(x);

        input.close();
    }
}

