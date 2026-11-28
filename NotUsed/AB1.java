package Dispatch;
class A1{
    void a1(int a){
        System.out.println("A1 a1 a = "+a);
    }
}

class B1 extends A1{
    @Override
    void a1(int a){
        System.out.println("B1 a1 ");
    }
}

public class AB1 {
    public static void main(String[] args) {
        // runtime dispatch (java can able to execute which method at runtime isit parent or child@Override)
        AB1 ab1  = new AB1();
        System.out.println(ab1); // classname@hashCode
        System.out.println(Integer.toHexString(ab1.hashCode())); /// Integer.toHexString(this.hashCode()) return hex string                                                                                                                                                 
    }
}
                                                                                                                                     