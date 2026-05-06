public class Teacher extends User {
    private String subject;
    private double salary;

    public Teacher(String name, String password, String subject, double salary) {
        super(name, password, "teacher");
        this.subject = subject;
        this.salary = salary;
    }

    // Getters and setters
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return super.toString() + ", Subject: " + subject + ", Salary: " + salary;
    }
}
