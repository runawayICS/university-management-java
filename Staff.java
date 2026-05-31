package HW3;

public class Staff extends User {
    private double salary;
    private String[] subjects = new String[100];
    private int indexOfSubject = 0;
    public Staff(){
    }
    public Staff(int id, String login, String password, String name, String surname, double salary){
        super(id, login, password, name, surname);
        this.salary = salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return this.salary;
    }
    public void addSubject(String subject){
        if(indexOfSubject < 100 ){
            subjects[indexOfSubject] = subject;
            indexOfSubject++;
        }
    }
    public void showSubjects(){
        for (int i = 0; i < indexOfSubject; i++) {
            System.out.println(subjects[i]);
        }
    }
    @Override
    public String toString(){
        return super.toString() + " Salary: " + salary;
    }
}
