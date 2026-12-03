import java.util.Scanner;

public class main {
public static void main(String[] args){
Scanner s = new Scanner(System.in);
String len = s.nextLine();
Scanner sc = new Scanner(len);
Scanner sca = new Scanner(len);
int num = 0;
while (sc.hasNextInt()){
sc.nextInt();
num++;
        }

int[][] input = new int[num][2];

int i = 0;
while (sca.hasNextInt()) {
input[i][0] = sca.nextInt();
input[i][1] = sca.nextInt();
i++;
        }

int hubx = input[0][0];
int huby = input[0][1];

long closest = 100000;
long nextClosest = 100000;
int city = 0;


for (int c = 1; c < num/2; c++){
int comparex = input[c][0];
int comparey = input[c][1];

int pone = (hubx - comparex) * (hubx - comparex);
int ptwo = (huby - comparey) * (huby - comparey);
int pthree = pone + ptwo;
long distance = sqrt(pthree);

if (distance < closest){
nextClosest = closest;
closest = distance;
            }

else if (distance < nextClosest){
nextClosest = distance;
            }

        }
System.out.println(nextClosest);
    }

public static long sqrt(int y) {
long min = 1;
long max = 55108;

while (min <= max) {
long mid = (max + min) / 2;
long result = (mid * mid);

if (result <= y){
min = mid + 1;
            }

if (result > y){
max = mid - 1;
            }

        }

long x = min - 1;

return x;

    }

}

