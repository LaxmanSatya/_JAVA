
import java.util.Scanner;

public class Rectangle{

    double width;
    double height;

    public Rectangle(){
        this(0., 0.);
    }
    public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
    }

    double area(){
        return width*height;
    }
    void printDetails(){
        if(width == 0 && height ==0){
            System.out.println("Reactangle : 0");  
        } else {
            System.out.println("Width and Height of Reactangle : " + width + " and " + height + " So, Area : "+ area());
        }
    }

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String []args){
        Scanner scan = new Scanner(System.in);
        try{
            double ue_width, ue_height; /// User entered width and user entered height

            System.out.println("....Rectangle Programming Running....");

            System.out.println("Enter Width and Height of Rectangle");

            ue_width = scan.nextDouble();
            ue_height = scan.nextDouble();
            
            Rectangle rectangle = new Rectangle(ue_width, ue_height);
            rectangle.printDetails();
        } catch(Exception e){
            System.err.println(e.getClass().getSimpleName() + " : " + e.getMessage());
        } 
        finally {
            scan.close();
        }
    }
}
