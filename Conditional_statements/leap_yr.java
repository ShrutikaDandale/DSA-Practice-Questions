import java.util.*;
public class leap_yr {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.println("enter yr: ");
         int yr = sc.nextInt();

         if(yr % 400 == 0){
            System.out.println("leap yr");
         } else if(yr % 4 ==0 && yr % 100 != 0) {
            System.out.println("leap yr");
         }
         else {
            System.out.println("no leap yr");
         }

    }
}
