class Resource implements AutoCloseable{

    public Resource(){
        System.out.println("Resource Initilizing... ");
    }

    public void doWork(){
        System.out.println("Working");
    }

    @Override 
    public void close(){
        System.out.println("Resource Closed.");
    }
}

public class TryWithResource {
    public static void main(String[] args) {
        /// try-with-resource
        try(Resource rSrc = new Resource()){
            rSrc.doWork();
        }
    }
}


/*
lsc@fedora:~/UniversityData/_Java/Try-With-Resources$ java TryWithResource.java
Resource Initilizing... 
Working
Resource Closed.

*/

/// here, try() tells JVM class close
/// AutoClosable gives what should happen after close.
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
/// 
