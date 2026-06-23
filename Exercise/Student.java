package Exercise;

public class Student implements Ex3 {
	 public void fetchStudent(int id) {
	        System.out.println("Fetching Student with ID: " + id);
	    }

	    public void editStudent(int id) {
	        System.out.println("Editing Student with ID: " + id);
	    }

	    public void saveStudent(Student student) {
	        System.out.println("Student details saved.");
	    }

	    public void deleteStudent(int id) {
	        System.out.println("Deleting Student with ID: " + id);
	    }
}
