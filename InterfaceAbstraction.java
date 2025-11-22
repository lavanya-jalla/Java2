interface Animal{
    public void walk();
}
interface Herbivore{
void eats();
}
class Horse implements  Animal,Herbivore{

    Horse() {
        System.out.println("Created animal Horse");
    }
    public void walk(){
        System.out.println("Walks on legs");
    }
    public void eats(){
        System.out.println("eats grass");
    }
    
}
class Hen implements Animal{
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


public class InterfaceAbstraction{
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


    
}
