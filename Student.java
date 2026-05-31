package HW3;

public class Student extends User{
    private double gpa;
    private String[] courses = new String[100];
    public Student(){

    }
    public Student(int id, String login, String password, String name, String surname, double gpa){
        super(id, login, password, name, surname);
        this.gpa = gpa;
    }
    public void setGpa(double gpa){
        this.gpa = gpa;
    }
    public double getGpa(){
        return this.gpa;
    }
    private int indexOfCourses;
    public void addCourse(String course){
        if(indexOfCourses < 100 ){
            courses[indexOfCourses] = course;
            indexOfCourses++;
        }
    }
    public void showCourses(){
        for (int i = 0; i < indexOfCourses ; i++) {
            System.out.println("Courses: " + courses[i] + " ");
        }
    }
    public String toString(){
        return super.toString() + " GPA: " + gpa;
    }
}
