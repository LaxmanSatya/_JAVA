package Inheritance;
class Parent{

    String gender;
    String surname;
    String address;
    String properties; /*Ignore */
    String basicNeeds; /*Ignore */
    int money;

    public Parent(
        String gender,
        String surname,
        String address,
        int money
    ){
        if(surname != null && address != null && money > 0){
            this.gender = gender;
            this.surname = surname;
            this.address = address;
            this.money = money;
        }
    }
}

class Child extends Parent{
    public Child(
        String gender,
        String surname,
        String address,
        int money
    )
    {
        super(gender,surname, address, money); /* parent value pass byb super constructor. */ // must be first line.
    }

    public void print(){
        System.out.println("\nParent to Children :  \n Gender: "+gender+"\nSurname: "+surname+"\n Address:\n"+address+"\n Money\n"+money);
    }
}

public class SingleLevel {
    public static void main(String[] args) {
        Child boy = new Child("Male","Relangi", "3-31, Chintaluru, AlumuruMandal, EastGodavari Distinct, AndhraPradesh, India, Earth, SolarSystem, MilkyWay Galaxy, 3Dimensioanl Reality,...", 1000000);
        boy.print();
    }
}
