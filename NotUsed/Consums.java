/*

import java.util.function.*;

class Consumeracceptdemo
{
public static void main(String[] args)
{
Consumer<String> c1=(k)-> System.out.println("Received / Accepted data about :" +k);
c1.accept("AAAAAAA");
}
}


*/

import java.util.function.Consumer;

public class Consums {
    public static void main() {
        Consumer<String> c1=(k)-> System.out.println("Received / Accepted data about :" +k);
        c1.accept("AAAAAAA");
    }
}
