package Day6_Practise;

import java.util.Scanner;

//Custom Exception
class InvalidPINException extends Exception {
 public InvalidPINException(String message) {
     super(message);
 }
}

//ATM Class
class ATM {
	

 private int correctPIN = 1234;

 // Method 
 public void validatePIN(int enteredPIN) throws InvalidPINException {
     if (enteredPIN != correctPIN) {
         throw new InvalidPINException("Incorrect PIN");
     } 
     else 
     {
         System.out.println("PIN Verified Successfully");
     }
 }
}

//Main Class
public class AtmProject {
 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     ATM atm = new ATM();

     try {
         System.out.println("Insert your ATM Card");

         System.out.print("Enter your PIN: ");
         int pin = sc.nextInt();

         
         atm.validatePIN(pin);

         System.out.println("Access Granted. You can proceed with transactions");

     } 
     catch (InvalidPINException e) 
     {
         System.out.println("Exception Caught: " + e.getMessage());

     }
     catch (Exception e) 
     {
         System.out.println("Something went wrong");

     } 
     finally 
     {
         System.out.println("Transaction logged successfull");
         sc.close();
     }
 }
}