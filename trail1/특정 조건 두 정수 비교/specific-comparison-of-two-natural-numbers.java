import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int result_1;
        int result_2;

        if (a < b) result_1 = 1;
        else result_1 = 0;
        if (a == b) result_2 = 1;
        else result_2 = 0;
        System.out.println(result_1 + " " + result_2);
    }
}