package Exercise;

public class Wrapperclass {

	public static void main(String[] args) {
		String age = "21";
		String mark = "89.5";
		int salary = 35000;
		double percentage = 87.75;
		char section = 'A';
		
		int agevalue=Integer.parseInt(age);
		System.out.println(agevalue);
		double markValue = Double.parseDouble(mark);
		String salaryStr = Integer.toString(salary);
		String percentageStr = Double.toString(percentage);
		Integer n1 = 100;
	    Integer n2 = 200;
	    int compareResult = Integer.compare(n1, n2);
	    int max = Integer.max(n1, n2);
	    int min = Integer.min(n1, n2);
	    Integer objInt = 500;
        int primitiveInt = objInt.intValue();
        Double objDouble = 75.5;
        double primitiveDouble = objDouble.doubleValue();
        boolean isLetter = Character.isLetter(section);

        System.out.println("Mark: " + markValue);
        System.out.println("Salary String: " + salaryStr);
        System.out.println("Percentage String: " + percentageStr);
        System.out.println("Compare Result: " + compareResult);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Primitive Int: " + primitiveInt);
        System.out.println("Primitive Double: " + primitiveDouble);
        System.out.println("Section is Letter: " + isLetter);
	}

}
