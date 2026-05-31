package HW3;

public class Main {
    public static void main(String[] args){
        Student student1 = new Student(1, "artem_shestov", "stealth", "Artem", "Shestov", 2.67);
        student1.addCourse("Calculus II ");
        Student student2 = new Student(2, "tassio", "tassioRAGE","Alikhan", "Mukhtar", 2.90);
        student2.addCourse("Algorithms and Data Structures ");
        Student student3 = new Student(3, "landonix", "vadim_baranaykas","Vadim","Streltsov", 3.90);
        student3.addCourse("Calculus I");
        student3.addCourse("Algorithms and Data Structures");
        Staff staff1 = new Staff(4, "magzhan_123", "Magzhan123%*9","Magzhan"," Aitmuratov", 12.000);
        staff1.addSubject("History of Kazakhstan");
        Staff staff2 = new Staff(5, "DaniilEm", "st9$fg013f","Daniil","Emelya", 9000);
        staff2.addSubject("PE");
        Staff staff3 = new Staff(6, "AnnabelhOward","howardARZ01Anne","Annabel","Howard",10000);
        staff3.addSubject("Calclus II");
        User user1 = new User(7, "guest1","ah89_$57f","Don","Kalderon");
        User user2 = new User(8, "guest2", "ghlztv13g","Seansize","Lizergin");
        User user3 = new User(9, "guest3", "123321qwerty", "Solzh", "Syntax");
        System.out.println(user1.toString());
        System.out.println(user2.toString());
        System.out.println(user3.toString());
        student3.showCourses();
        staff3.showSubjects();
    }
}
