public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ahmad", "101", new double[]{88, 85, 90}),
            new Student("Saira", "102", new double[]{92, 78, 95}),
            new Student("Hashir", "103", new double[]{65, 80, 60})
        };

        for (Student s : students) {
            System.out.printf("%s (%s): %.2f%n", s.getName(), s.getRollNo(), s.average());
        }
    }
}
