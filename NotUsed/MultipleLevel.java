package I.Inherits;
interface interface1{
        int field = 1;
        default void methodA(){
            System.out.println("Iam default method behaviour in interface1 and my name is methodA.");
        };
}
interface interface2{
        int field = 2;
        default void methodA(){
            System.out.println("Iam default method behaviour in inteface2 my name is methodA. created by default keyword.thank to interfaces and default keyword.");
        };
}

class InheritMultipleLevel implements interface1, interface2{
    @Override 
    public void methodA(){
        System.out.println("Iam overrided the default method behaviour by @Override");
        interface2.super.methodA();
        System.out.println("iam Field From interface2 : "+interface2.field);
    }
}

public class MultipleLevel {
    public static void main(String[] args) {
     InheritMultipleLevel letinherit= new InheritMultipleLevel();
     letinherit.methodA();  
    }
}
