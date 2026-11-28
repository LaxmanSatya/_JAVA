package GPT;
/*
QUESTION 2
2A) Constructor Overloading and Constructor Chaining
Concept: Default constructor, parameterized constructor and this().

Code:
*/

class ConstrOLChaining {

    ConstrOLChaining() {
        System.out.println("I am default");
    }

    ConstrOLChaining(int length, int breadth) {

        this();

        System.out.println("Area: " + (length * breadth));
    }

    public static void main(String[] args) {

        ConstrOLChaining t = new ConstrOLChaining(10, 5);
    }
}
/*
Output:
I am default
Area: 50


Explanation:
1. Two constructors are created.
2. Test() is the default constructor.
3. Test(int length, int breadth) is the parameterized constructor.
4. this() calls another constructor in the same class.
5. Constructor chaining executes the default constructor first.
Remember: this() must be the first statement inside a constructor.
*/