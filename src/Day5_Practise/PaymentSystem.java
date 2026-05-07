package Day5_Practise;

interface Payment{
	void pay(double amount);
	
	default void transactioninfo(){
	 System.out.println("Transaction started.....");
	}
}

class CreditCardPayment implements Payment{
	
	public void pay(double amount) {
		System.out.println("Paid: " + amount + " using credit Card");
	}
}
class UPIPayment implements Payment{
	public void pay(double amount) {
		System.out.println("Paid: " + amount+ " using UPI");
	}
}
public class PaymentSystem {

	public static void main(String[] args) {
		Payment p1 = new CreditCardPayment();
		p1.transactioninfo();
		p1.pay(2000);

		System.out.println("===============");
		
		Payment p2 = new UPIPayment();
		p2.transactioninfo();
		p2.pay(500);
	}

}
