interface A {
void show();
    
}
interface B {

    void pump();
}
class C implements A,B {

   public void show(){
        System.out.println("hi");
    }

   public void pump(){
        System.out.println(("bye"));
    }
}  
    public class inter {
    
    
    public static void main(String[] args) {
        C obj =new C();
        obj.show();
        obj.pump();



}
}
