public class EarlyBinding {
    public static void Overload(int a){
        System.out.println(a);
    }
    public static void Overload(String b){
        System.out.println(b);
    }
    public static void Overload(Double c){
        System.out.println(c);
    }
    public static void main(String[] args) {
        EarlyBinding.Overload(3.142109876543);
        EarlyBinding.Overload("StringName");
        EarlyBinding.Overload(200000000);
    }
}
