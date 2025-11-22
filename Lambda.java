@FunctionalInterface
interface A{
    int show(int i,int j);


}
// class B implements A{
//     public void show(){
//         System.out.println("Hello Lavanya");
        
//     }
// }



public class Lambda {
    public static void main(String[] args) {
        A obj= (i,j)->i+j;
           int result= obj.show(4,5);
           System.out.println(result);
           
    }
}
   