/*
import java.util.function.Supplier;

Supplier<String> ref= () -> {
    /// some code
    return StringType;
}

/// prefinded method. get access return of Supplier interface 
ref.get();

*/

import java.util.function.Supplier;

public class OTE{

    static String getotp(){
        Supplier<String> new_otp = () ->{
            String otp = "";
            int in=4;
            for(int i = 1; i<=in;i++)
                {
                    otp+=(int)(Math.random()*10);
                }
            return otp;
        };
        return new_otp.get();
    }

    static void outputDisplay(String input){
        System.out.println("\033[96mYou OTP: \033[92m"+input+"\033[94m It vaild in \033[91m10min\033[0m");
    }

    public static void main(String[] args) {
        /// display output
        OTE.outputDisplay(OTE.getotp());
    }
}