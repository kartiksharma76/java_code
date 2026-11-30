package BasicCodingQuestion.oops;

class Student{
    String name; int age ;
    Student(){
        name = "Unknown";
        age = 0;
    }
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
}
public class ConstructorEx {
    public static void main(String[] args) {
        Student a = new Student();
        Student b = new Student("Riya", 19);
        System.out.println("call a :" + a.name +"," + b.age );
        System.out.println("call b :" + b.name + "," + b.age);
    }
}
