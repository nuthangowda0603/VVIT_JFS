public class Multipleobjects{
    public static void main(String[] args){
        Student student1 = new Student();
        Student student2 = new student();
        student1.name = "Nuthan";
        student2.name = "Gagan";
        student2.age = 23;

        student1.printstatus();
        student2.printstatus();

    }

}