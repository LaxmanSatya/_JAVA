
public class C 
{
    String javis;
    /// default Constructor
    public C()
    {
        this("Javis");
    }
    public C(String javis)
    {
        this(javis, true);
    }
    public C(String JIV, boolean ai)
    {
        this.javis = JIV;
        System.out.println("Output:\n==========");
        System.out.println("ai: "+javis+", Ai mode: "+ai);
    }

    public static void main(String[] args) {
        new C(); // calling Default Constructor it call one parameter Constructor call 2 parameter constructor it done that action. 
    }
}
