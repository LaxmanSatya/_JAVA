interface Face{
    void add();
}
class newer extends Face{

};-
public class BoilerMethods{
    public static void main(String[] args) {
        Face newface = new Face(){
            @Override
            void add(){
                System.out.println("hello");
            };
        };
    }
}