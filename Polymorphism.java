class Student{
    String name;
    int age;
    // public void print(){
    //     System.out.println(this.name);
    //     System.out.println(this.age);

    // }
    public void print(String name){
        System.out.println(name);
    }
    public void print(int age){
        System.out.println(age);
    }
    public void print(String name,int age){
        System.out.println(name + " "+ age);
      
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Student obj=new Student();
       obj.age=20;
       obj.name="Rakesh";
        obj.print(obj.name,obj.age);
        
    }
    
}
