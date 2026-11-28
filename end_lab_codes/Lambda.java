/*
8. Functional Interface, Lambda Expression and Arithmetic Exception
8(a). Functional Interface using Lambda

Code
*/
interface Calculate {
    int add(int a, int b);
}

class Lambda {
    public static void main(String[] args) {

        Calculate c = (a, b) -> a + b;

        System.out.println(c.add(10, 20));
    }
}

/*
30

Explanation
- Functional interface contains exactly one abstract method.
- Lambda expression provides its implementation.
- (a, b) -> a + b adds two numbers.
*/