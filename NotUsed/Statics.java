
public class Statics {

    /// static class can access using class name
    static class Car{
        static String carColor;
        Car(){/// Constrcutor Chaining
            this("green");
        }
        Car(String carColor){
            this.carColor = carColor;
        }
        void printCarColor(){
            System.out.println(carColor);
        }
    }
    public static void main(String args[]){
        Car BMW = new Car();
        BMW.printCarColor();
    }
}
