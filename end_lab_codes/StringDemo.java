/*
3. String Operations
Question: Find length, substring, remove whitespaces, replace vowels and concatenate Java.
*/
public class StringDemo {
    public static void main(String[] args) {

        String s = "Hello Java";

        // Length
        System.out.println("Length: " + s.length());

        // Substring
        System.out.println("Substring: " + s.substring(0, 5));

        // Remove whitespaces
        System.out.println("Without spaces: " +
                s.replaceAll("\\s", ""));

        // Replace vowels
        System.out.println("Replace vowels: " +
                s.replaceAll("[aeiouAEIOU]", "h"));

        // Concatenate
        System.out.println("Concatenate: " + s.concat("Java"));
    }
}
/*
Length: 10
Substring: Hello
Without spaces: HelloJava
Replace vowels: Hhllh Jhv h
Concatenate: Hello JavaJava

===============================================

Explanation
------------------
Method	Purpose
length()	Finds string length
substring()	Extracts part of string
replaceAll()	Replaces matching characters
concat()	Joins two strings

*/