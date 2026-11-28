/*
2. WordProcessor – List, Palindrome and Vowels
Question: Store multiple WordProcessor objects in a List. Check palindrome and count vowels.
*/

import java.util.*;

class WordProcessor {
    String sentence;

    WordProcessor(String s) {
        sentence = s;
    }

    public static void main(String[] args) {

        List<WordProcessor> list = new ArrayList<>();

        list.add(new WordProcessor("Madam"));
        list.add(new WordProcessor("Hello"));
        list.add(new WordProcessor("Level"));

        for (WordProcessor w : list) {

            String s = w.sentence;
            String rev = new StringBuilder(s).reverse().toString();

            if (s.equalsIgnoreCase(rev)) {
                System.out.println("Palindrome: " + s);
            }

            int count = 0;

            for (int i = 0; i < s.length(); i++) {
                char ch = Character.toLowerCase(s.charAt(i));

                if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                    count++;
                }
            }

            System.out.println(s + " vowels: " + count);
        }
    }
}

/*
OUTPUT:- 
========

Palindrome: Madam
Madam vowels: 2
Hello vowels: 2
Palindrome: Level
Level vowels: 2

------------------------------------------------------------------------------------

Explanation
- ArrayList stores multiple objects.
- StringBuilder.reverse() reverses the string.
- equalsIgnoreCase() checks palindrome without considering uppercase/lowercase.
- charAt() reads each character.
- The if condition counts vowels.
*/