class Encapsulation{
    String name;
    protected String email;
    public int age;
    private String  password;

public String getPassword(){
    return this.password;
}
public void setPassword(String pass){
    this.password=pass;
}
}

public class AcessModifier {
  public static void main(String[] args) {
    Encapsulation obj=new Encapsulation();
    obj.name="Lavanya";
    obj.email="lavanya@gmail.com";
    obj.age=19;
    obj.setPassword("abcd");
    System.out.println(obj.getPassword());
  }
    
}
