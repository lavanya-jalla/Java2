abstract class Animal{
    abstract void walk();
    Animal() {
        System.out.println("Create a new animal");
    }
    public void eats(){
        System.out.println("Animal eats ");
    }

    
}
class Horse extends Animal{

    Horse() {
        System.out.println("Created animal Horse");
    }
    public void walk(){
        System.out.println("Walks on legs");
    }
    
}
class Hen extends Animal{
    Hen() {
       System.out.println("Wow, you have created a Chicken!");
   }

    public void walk(){
        System.out.println("walks on 2 legs");
    }
    public void jumps(){
        System.out.println("it jumps");
    }
}


public class Abstraction {
    public static void main(String[] args) {
        Horse obj=new Horse();
        obj.walk();
        obj.eats();
        Hen h1=new Hen();
        h1.eats();
        h1.jumps();
        h1.walk(); 
        
    }
    
}
