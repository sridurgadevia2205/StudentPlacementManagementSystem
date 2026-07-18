package model;
public class Student {

    private String name;
    private String email;
    private String password;
    private String phone;
    private String department;
    private double cgpa;
    private int graduationYear;
    private String resumePath;

    public Student(String name, String email, String password,
                   String phone, String department,
                   double cgpa, int graduationYear,
                   String resumePath) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.department = department;
        this.cgpa = cgpa;
        this.graduationYear = graduationYear;
        this.resumePath = resumePath;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public double getCgpa() {
        return cgpa;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public String getResumePath() {
        return resumePath;
    }
}