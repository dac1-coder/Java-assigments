import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int hubx = s.nextInt();
        int huby = s.nextInt();

        long closest = Long.MAX_VALUE;
        long nextClosest = Long.MAX_VALUE;
        int closestCity = 0;
        int nextCity = 0;
        int city = 1;

        while (s.hasNextInt()) {
            long dx = hubx - s.nextInt();
            long dy = huby - s.nextInt();
            long d = dx * dx + dy * dy;

            if (d < closest) {
                nextClosest = closest;
                nextCity = closestCity;
                closest = d;
                closestCity = city;
            } else if (d < nextClosest) {
                nextClosest = d;
                nextCity = city;
            }
            city++;
        }

        System.out.println(nextCity);
        s.close();
    }
}
