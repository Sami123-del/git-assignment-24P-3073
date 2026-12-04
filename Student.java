public class Student {
    private String name;
    private String rollNo;
    private double[] marks;

    public Student(String name, String rollNo, double[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public double average() {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        return marks.length == 0 ? 0 : total / marks.length;
    }

    public String grade() {
         double avg = average();
        if (avg >= 85) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        return "F";
    }

}
