/// HelloWorld 
class HelloWorld{
    public HelloWorld(){
        System.out.println("Hello Java World");
    }
}

/// Person Class name age fileds of that class
class Person{
    String name;
    int age;
}

/* Rectange Program in Java */
class Rectangle{
    private double width;
    private double height;

    // Constructs new Rectangle with specified width, height
    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    /* calculate area  */
    public double areaofRectangle(){
        return this.width*this.height;
    }

    /* calculate parimeter distnace around Retangle */
    public double parimeterOfRectangle(){
        return 2*(width+height);
    }

    /* getters and setter for good partice 
      
      *easy to access field if it private
    
      */
    public void setWidth(double width){
        this.width = width;
    }
    public void setHeight(double height){
        this.height = height;
    }

    public double getWidth(){
        return this.width;
    }
    public double getHeight(){
        return this.height;
    }
}

public class BasicsOfOopsJava{
    public static void main(String[] args) {
        
    }
}

