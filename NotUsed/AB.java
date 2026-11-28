package Dispatch;
class A{
    void a() {
        System.out.println("A a");
    }
}

class B extends A{
    @Override
    void a(){
        System.out.println("B a");
    }

    void b(){
        System.out.println("B b");
    }
}


public class AB {
    public static void main(String[] args) {
        /// runtime dispatch
        A aa = new B();

        aa.a();

        /// A need to see and call B b() by downcast it possible
        /// 
        /// 100 % Safe way
        if(aa instanceof B){
            /// Down cast
            B bb = (B) aa; /// Child new_obj = (Child) Parent Obj;
            bb.b();
        }
    }
}
