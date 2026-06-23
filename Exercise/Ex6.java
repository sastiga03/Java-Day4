package Exercise;
import java.util.*;
public class Ex6 {
	public static void main(String [] args) {
		Scanner sc =new Scanner(System.in);
		try {
			 int num= sc.nextInt();
	            int num1= sc.nextInt();
	            int res=num/num1;
	            System.out.println("The output is : "+ res);
		}
		catch(Exception e) {
			System.out.print("Cannot divide by zero");
		}
		
	}
}
