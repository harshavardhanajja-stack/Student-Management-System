public class StudentDAOTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Delete student with ID 101
        dao.deleteStudent(101);

        // Verify deletion
        Student student = dao.searchStudent(101);

        if (student == null) {
            System.out.println("Deletion verified successfully!");
        } else {
            System.out.println("Student still exists!");
        }
    }
}