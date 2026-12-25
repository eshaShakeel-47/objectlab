package objectlab;

public class Student {

    private String rollNo;
    private String name;
    private double cgpa;

    public Student(String rollNo, String name, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "Student[rollNo=" + rollNo +
                ", name=" + name +
                ", cgpa=" + cgpa + "]";
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student other = (Student) obj;

        return rollNo.equals(other.rollNo);
    }
}