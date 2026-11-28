/*

import java.util.function.*;

class Supplierdemo1
{
public static void main(String[] args)
{
Supplier<String> genotp=()-> {
							String otp="";
							for(int i=1;i<=6;i++)
								{
									otp=otp+(int)(Math.random()*10);
								}
							return otp;
						};
System.out.println("Your otp is "+genotp.get()+" valid for 4 mins");
}
}

*/

import java.util.function.Supplier;

public class OTP {
    public static void main(String[] args)
        {
        Supplier<String> genotp=()-> {
                            String otp="";
                            for(int i=1;i<=6;i++) // 6 digits generate 6 loop iterations
                                {
                                    otp=otp+(int)(Math.random()*10); /// [?] implicitly cancatination applyed by java. as like `js`
                                }
                            return otp;
                        };
        System.out.println("Your otp is "+genotp.get()+" valid for 4 mins");
        }
}
/*

Supplier<String> genotp = () -> {
        String otp="";
        int n = 4;
        for(int i = 1; i <= n; i++)
        {
            otp += (int)(Math.random()*10);
        }
        return otp;
}
        
*/
