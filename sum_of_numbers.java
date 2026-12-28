import java.util.*;
public class sum_of_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int currsum = 0;
        int totalsum = 0;
        for(int i=0; i <=num; i++){
            currsum = i;
            totalsum += currsum ;
        }
        System.out.println(totalsum);
        
    }
    
}
