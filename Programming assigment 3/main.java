import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;


public class main {
    static HashSet<String> found = new HashSet<>();

    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);
        int y = scanner.nextInt();

        String[] words = new String[y];
        for (int i = 0; i < y; i++){
            words[i] = scanner.next();

        }
        
        boolean[] used = new boolean[y];
        for (int i = 0; i < y; i++){
            used[i] = true; 
            rec(words[i], 0, used, words);
            used[i] = false;
        }
    
        System.out.println(found.size());
    }

    public static void rec(String target, int pos, boolean[] used, String[] words) {
        if (pos == target.length()){
            found.add(Arrays.toString(used));
            return;
        }
        
        for (int i = 0; i < words.length; i++){
            if (!used[i] && target.startsWith(words[i], pos)) {
                used[i] = true;
                rec(words[i], pos + words[i].length(), used, words);
                used[i] = false;

            }

        }

    }
}
