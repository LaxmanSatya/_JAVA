public class ClassObjExample {
    /*
    for single file compilation.
    no need to multiple .class files
    */
    /*
    other static members can access. 
    no need ClassObjExample Instance object.
    */
    static class Car{
        String color;

        Car(String color){
            this.color = color;
        }
    }
    public static void main(String []args){
        Car myCar = new Car("Red");
        System.out.println("My car color is : "+myCar.color);
    }
}
