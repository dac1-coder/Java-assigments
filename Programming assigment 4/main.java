import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int battery = s.nextInt();
        int mapy = s.nextInt();
        int mapx = s.nextInt();

        int[][] map = new int[mapy][mapx];

        for (int i = 0; i < mapy; i++){
            for (int x = 0; x < mapx; x++)
            {
                map[i][x] = s.nextInt();
            }

        }

        int overall = 0;
        for (int i = 0; i < mapx; i++) {
           int total = map[0][i] + (best(i, 0, battery - 1, map, mapy, mapx));
           if (total > overall){
            overall = total;
           }
        }
        System.out.println(overall);
        
    }
        
    public static int best(int x, int y, int battery, int[][] map, int mapy, int mapx){
        int result = 0;
        int option2 = 0;
        int option3 = 0;
        int option4 = 0;

        if (battery == 0) return 0;
        int option1 = map[y][x] + best(x, y, battery - 1, map, mapy, mapx);
        if (x > 0){
            option2 = map[y][x-1] + best(x-1, y, battery - 1, map, mapy, mapx);
        }
        if ((x+1) < mapx){
            option3 = map[y][x+1] + best(x+1, y, battery - 1, map, mapy, mapx);
        }
        if ((y+1) < mapy){
            option4 = map[y+1][x] + best(x, y+1, battery - 1, map, mapy, mapx);
        }
        
        int max = option1;

        if (option2 > max){
            max = option2;
        }
        if (option3 > max){
            max = option3;
        }
        if (option4 > max){
            max = option4;
        }

        result = max;

        return result;
    }

    
}
