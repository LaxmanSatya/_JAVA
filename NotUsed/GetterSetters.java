
class Student{
    private int id;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }
    
    public int getId(){
        return this.id;
    }
}

public class GetterSetters
{
    public static void main(String args[]){
        Student s = new Student();

        s.setId(101);
        s.setName("Name");

        System.out.println(s.getId());
        System.out.println(s.getName());
    }
}
