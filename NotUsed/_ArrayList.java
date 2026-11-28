/// package DS_P;
import java.util.ArrayList;
import java.util.List;

public class _ArrayList<T> {
    
    public static <T> boolean removeOf(int index, T value){
        //// [TODO] : if index value correct remove elment. 
    }
    public static void main(String[] args) {
        ArrayList<String> emps = new ArrayList<>();
        emps.add("hello"); /// add one lement in array list by add()
        System.err.println(emps);

        /// add group of values in arraylist a time
        emps.addAll(List.of("A", "B", "C", "D"));
        System.err.println(emps);

        /// [*]add specific location with increase index count
        System.err.println("number of indexes before add new at specific index : "+emps.size()); System.err.println();
        emps.add(3, "L");
        System.err.println("Append element in specific index and increase indexes and shift other index elements");
        
        System.err.println("after specific add : emps : "+emps);
        System.err.println("number of indexes after add new at specific index : "+emps.size());

        /// get element from index
        String getElement = emps.get(0);
        System.err.println(" by get method index[0] : "+getElement);

        /// [*]set element not increase indexes
        System.err.println("number of indexes before set new at specific index : "+emps.size()); System.err.println();
        emps.set(0, "Z");
        System.err.println("number of indexes after set new at specific index : "+emps.size()); System.err.println();
        System.err.println();
        System.err.println(emps.get(0));

        /// indexOf first index
        /// lastIndexOf last index
        System.err.println(emps);
        System.err.println(emps.indexOf("AB"));
        System.err.println("Last index of: "+emps.lastIndexOf("B")); System.err.println("");

        /// sublist
        List<String> _sublist = emps.subList(1 , 3);
        System.err.println("new list from sub ArrayList "+_sublist +"<-"+emps);

        /// conatins, size, isEmpty
        System.err.println("ArrayList is Empty or not ny array.isEmpty() : "+emps.isEmpty());
        System.out.println("ArrayList Contains specific element : "+emps.contains("A"));
        System.out.println("Size of array : "+emps.size());

        /// remove, clean, trimToSize
        System.out.println("remove specfic element : "+emps.remove(emps.indexOf("Z"))); /// return removed element
        System.out.println("after remove Z :"+emps);
    }
}
