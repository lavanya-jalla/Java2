class Pen {
    String color;
    String type;
    
    public void write(){
        System.out.println("Writing something");
        System.out.println(color);
        System.out.println(type);
    
    }
}
class Student{
    String name;
    int age;
    public void print(){
        System.out.println(this.name);
        System.out.println(this.age);

    }

    // Student(String name,int age){
    //     this.name=name;
    //     this.age=age;
    
    // }
    Student(Student s2){
        this.name=s2.name;
        this.age=s2.age;

    }

    public Student() {
    }
    
}
public class OOPS{
    public static void main(String[] args) {
        // Pen obj=new Pen();
        // obj.color="Black";
        // obj.type="Gel";
        // obj.write();
         Student obj=new Student();
        //  obj.age=20;
        //  obj.name="Lavanya";
        obj.age=18;
        obj.name="Lavanya";
        Student s2=new Student(obj);
        s2.print();
        //  obj.print();
        

    }
}
