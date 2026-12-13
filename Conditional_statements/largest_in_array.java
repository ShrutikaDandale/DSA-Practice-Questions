public class largest_in_array {
    public static void largestnum(int arr[]) {
        
    int largest = arr[0];
    int i=0;
    
    for(i=0; i<arr.length; i++){
        if(arr[i] > largest){
            largest = arr[i];
     }
    } 
    System.out.println("Largest number is: " + largest);

  
    }
    public static void main(String[] args) {
        int arr[] = {34, 56, 32, 57, 87};
         largestnum(arr);
    }
}