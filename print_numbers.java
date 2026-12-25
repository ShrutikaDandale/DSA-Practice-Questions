import java.util.Scanner;

public class print_numbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter num");
        int num = sc.nextInt();
        int i=0;
        for(i=0; i<=num; i++){
            System.out.println(i);
        }




    }
}
