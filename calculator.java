import java.util.*;
public class calculator {
    public void add(int n1,int n2){
        System.out.println("hi");
       int  r=n1+n2;
        System.out.println(r);
    }
    

public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n1=sc.nextInt();
    int n2=sc.nextInt();
    calculator cal = new calculator();
    cal.add(n1, n2);
    
     
    


}
}