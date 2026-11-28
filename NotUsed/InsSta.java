/*
Instance members belong to individual objects (one copy per object),
while static members belong to the class itself (shared across all objects, with only one copy in memory).
*/

/// static fields are lock to class
/// instance fields are lock to class object

class Counter{ /// pascal case

    // share this field. across all objects of Counter class.
    static int totalObjects = 0;

    /// instance field (unique to each object, one per object)
    int objectId; /// camel case

    Counter() {
        totalObjects++; /// increment where shared location. of diffrent objects
        objectId = totalObjects; /// increment of different &memory locations of different objects
    }

    /// static, belongs to the class.
    static void printTotalObjects(){
        System.out.println("Total objects created: "+totalObjects);
    }
    /// instance, belongs to specified objects
    void printObjectId(){
        System.out.println("This is object ID: "+objectId);
    }
}

public class InsSta {
    public static void main(String[] args) {
        Counter.printTotalObjects();

        Counter c1 = new Counter();
        c1.printObjectId();

        Counter c2 = new Counter();
        c2.printObjectId();

        Counter.printTotalObjects();
    }
}
