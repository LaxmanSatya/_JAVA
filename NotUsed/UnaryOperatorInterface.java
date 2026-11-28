import java.util.function.*;


public class UnaryOperatorInterface{
    public static void main(String []args){
        /// lambda 
        /// 
        BiFunction<String, String, String> hello = (str1, str2) -> {
                return str1+str2;
        };
        UnaryOperator<String> returnString = (mssg) -> {
            return mssg;
        };

        System.out.println(hello.apply("Laxman", "Satya"));

        System.out.println(returnString.apply("LaxmanSatyaCharan"));
    }
}
