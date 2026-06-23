package Exercise;
import java.util.*;
public class Ex7 {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		 Scanner sc = new Scanner(System.in);
		try { 
		System.out.print("Enter the i: ");
        int i = sc.nextInt();

        System.out.println("Value at index " + i + " is " + arr[i]);
    
		}
		 catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Invalid index and Array index is out of range.");
	        }
	        catch (InputMismatchException e) {
	            System.out.println("Invalid input and Please enter an integer index.");
		}
		
	}

}
