class _Override{
    public int a(){
        return 1;
    }
}

public class LateBinding extends _Override{
    @Override
    public int a(){
        super.a();
        return 2;
    }
    public static void main(String[] args) {
        LateBinding lateBinding = new LateBinding();
        // i want access parent one how i should do that
        System.out.println(lateBinding.a());
    }
}
