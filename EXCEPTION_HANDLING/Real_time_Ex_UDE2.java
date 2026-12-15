//   ATM Withdrawal Exception
//   Scenario: ATM allows withdrawal only in multiples of 100.
//   If user enters any amount  throw InvalidDenominationException.

import java.util.Scanner;
class ATMInvalidDomainException extends Exception {
    ATMInvalidDomainException(String Msg) {
        super(Msg);
    }
}

class atmUser {
    double Balance = 14564;
    // String name;              // if you want to these two from multiple methods then only use 
    // double ammount;           // this. concept ( like you have commented )

    atmUser(String name, double ammount) {
      //  this.name = name;
      //  this.ammount = ammount;
        if (ammount % 100 != 0) {
            try {
                throw new ATMInvalidDomainException("your withdrawable ammount must be multiple of 100");
            } catch (ATMInvalidDomainException ae) {
                ae.printStackTrace();
            }
        }
         System.out.println("Dear " + name + " you Succesfully withdrawed "+ ammount  + "Required Ammount "+ (Balance-ammount));
    }

    void Condition() {
        /*if (ammount % 100 != 0) {
            try {
                throw new ATMInvalidDomainException("your withdrawable ammount must be multiple of 100");
            } catch (ATMInvalidDomainException ae) {
                ae.printStackTrace();
            }
        }*/
        // System.out.println("Dear " + name + " you Succesfully withdrawed "+ ammount  + "Required Ammount "+ (Balance-ammount));

    }

}

public class Real_time_Ex_UDE2 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        
        System.out.println("Enter Your Name :");
        String Username = sc.nextLine();


// sc.next() → Reads only one token (up to first whitespace).
// So if you type om khose, next() will only read "om" and leave "khose" in the input buffer.
// That leftover "khose" causes issues for the next nextDouble() call (it tries to parse "khose" as a number → error).
// sc.nextLine() → Reads the entire line (including spaces).
// Perfect for names like "om khose".

        
        System.out.println("Enter Ammount To WithDraw :");
        double ammountTowithDraw = sc.nextDouble();

        atmUser obj = new atmUser(Username,ammountTowithDraw);
        
        
                // obj.Condition();
       /*  atmUser obj = new atmUser("OM KHOSE", 1000);
        obj.Condition();
        atmUser obj1 = new atmUser("OM KHOSE ", 150);
        obj1.Condition();*/

    }
}
