import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        if ("S".equals(s)) System.out.println("Superior");
        else if ("A".equals(s)) System.out.println("Excellent");
        else if ("B".equals(s)) System.out.println("Good");
        else if ("C".equals(s)) System.out.println("Usually");
        else if ("D".equals(s)) System.out.println("Effort");
        else System.out.println("Failure");
    }
}