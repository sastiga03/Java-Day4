package Exercise;

public class Ex1Main {

	public static void main(String[] args) {
		PermanentEmployee p = new PermanentEmployee();
        p.displayCompanyName();
        p.calculateSalary();

        System.out.println();

        ContractEmployee c = new ContractEmployee();
        c.displayCompanyName();
        c.calculateSalary();

	}

}
