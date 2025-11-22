class Shape{
    public void area(){
        System.err.println("Area printing");
    }

}
class Traingle extends Shape{
    public void area(int l,int b){
        System.out.println(0.5 * l*b);
    }
}
class EquiTraingle extends Traingle{
    public void area(int l,int b){
        System.out.println(1/2 * l*b);
    }
}
class Square extends Shape{
    public void area(int s){
        System.out.println(s*s);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Traingle t1=new Traingle();
        t1.area(2,3);
    
        Square s1=new Square();
        s1.area(4);
        
    }
    
}
