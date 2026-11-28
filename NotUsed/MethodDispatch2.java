package Dispatch;
/*
METHOD-DISPATCHs:-
====================
    selcting which method to exectute it using reference type and method signature.

    (dynamic)Runtime-Dispatch : selecting which method to execute at runtime dynamically by jvm using reference type and method signature.

    (static )CompileTime-Dispatch : selecting which method to execute at compile time using reference type and method signature.
*/
/// Runtime dispatch
class Animal{
    void sound(){
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}

class Cat extends Animal{
    @Override 
    void sound(){ /// method overriding  runtime-polymorhism. (Dynamic) late binding.
        System.out.println("Cat meows");
    }
}

/// compiletime dispatch
class Parent {
    void surname(){
        System.out.println("Surname: `Relangi`");
    }
}

class Child extends Parent{
    void surname(String new_surname){ /// method overloading compiletime-polymorphism (static) early binding
        System.out.println("New Surname is `"+new_surname+'`');
    }
}

public class MethodDispatch2 {
    public static void main(String []args){

        //// this dispatch in java work with inheritance and polymorhism.
        System.out.println("Runtime dispatch (Dynamic) -----------------------------");
        
        Animal a;

        a = new Dog(); /// java execute dog overridden sound() methods.
        a.sound(); /// Dog barks method dispatch using parent reference;

        a = new Cat(); /// java execute cat overridden sound().
        a.sound(); /// Cat meows method dispatch using parent reference;

        System.out.println("---------------------------------------");
        System.out.println("Compiletime dispatch (Static)----------------------");

        /// this happend by method signature (overloading)
        Parent parent = new Child();

        parent.surname(); /// Surname `Relangi`
    }
}
