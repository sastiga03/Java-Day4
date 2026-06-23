package Exercise;
import java.util.Scanner;
public class Ex8main {
	public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            System.out.print("Enter Age: ");
	            int age = sc.nextInt();

	            if (age < 18) {
	                throw new InvalidAge("Age should be 18 and above");
	            }

	            System.out.println("Eligible for registration");

	        } catch (InvalidAge e) {
	            System.out.println(e.getMessage());
	        }

	        sc.close();
	    }
	}
