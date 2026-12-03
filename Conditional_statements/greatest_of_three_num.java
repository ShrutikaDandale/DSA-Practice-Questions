import java.util.*;
import java.util.Scanner;

public class greatest_of_three_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

          System.out.println("enter a: ");
          int a = sc.nextInt();
          System.out.println("enter b: ");
          int b = sc.nextInt();
          System.out.println("enter c: ");
          int c = sc.nextInt();

             if (a == b && b == c) {
            System.out.println("All numbers are equal");

        } else if (a >= b && a >= c) {
            System.out.println("a is greatest");

        } else if (b >= a && b >= c) {
            System.out.println("b is greatest");

        } else {
            System.out.println("c is greatest");
        }
        
        sc.close();
    }
}
