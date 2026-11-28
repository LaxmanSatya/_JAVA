import java.io.FileInputStream;

public class ForgotClose{
    public static void main(String[] args) {
        FileInputStream iostream = new FileInputStream("./test_file.txt");
        // read file
        // forgot close
    }
}