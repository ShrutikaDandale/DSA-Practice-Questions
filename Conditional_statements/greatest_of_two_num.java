

import java.util.*;
public class greatest_of_two_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a: ");
        int a = sc.nextInt();

        System.out.println("enter b: ");
        int b = sc.nextInt();

        if(a>b){
            System.out.println("greatest: " + a);
        } 
        else if (a == b){
            System.out.println("both are equal");
        } 
        else {
            System.out.println("greatest: " + b );
        }
        sc.close();
    }
}
