import java.util.function.*;

class Suppliergetdemo
{
public static void main(String[] args)
{
Supplier<String> s1=()-> {
String fn="AAAAA ";
String ln="BBBBB";
return fn.concat(ln);
};
System.out.println("The full name is : "+s1.get());
}

}