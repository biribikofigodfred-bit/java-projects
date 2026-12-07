import java.util.Scanner;
public class arrayreversal {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //user input & size of array

    System.out.println("how many numbers do you want to enter");
    
    int size = input.nextInt();

    System.out.println("Enter " + size + " numbers");

   int[] numbers = new int[size];

   for(int i = 0; i < numbers.length; i++){
    numbers[i] = input.nextInt();
   }
  
//    display original array

   System.out.println("\noriginal array: ");
   
   for(int i = 0; i < numbers.length; i++){
    System.out.print(numbers[i] + " ");
   }

//    reverse array

 int left = 0;
 int right = numbers.length - 1;
 
  while(left < right){
    int temp = numbers[left];
 numbers[left] = numbers[right];
 numbers[right] = temp;
 left++;
 right--;
  }

  System.out.println("\nreversed array: ");

  for(int i = 0; i < numbers.length; i++){
     System.out.print(numbers[i] + " ");
  }


 input.close();
    }
}
