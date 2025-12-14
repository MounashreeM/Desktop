 class A {
    A(){
        System.out.println("in a");
    }
}
class sup extends A {
 
    sup(int n,int n2){
           super();
        System.out.println("b in ");
    }
    sup(int n){
        this(10,30);
        System.out.println("in 2");
    }
}
class demo{
    public static void main(String[] args){
        sup a=new sup(10);
        
    }
}
