package Exercise;

public class Ex3Main {

	public static void main(String[] args) {
		 Ex3 sa = new Student();

	        sa.fetchStudent(101);
	        sa.editStudent(101);
	        sa.saveStudent(new Student());
	        Student s = new Student();
	        s.deleteStudent(101);

	}

}
