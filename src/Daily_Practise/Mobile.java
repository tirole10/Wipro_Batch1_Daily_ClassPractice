package Daily_Practise;

public class Mobile {
 String brand;
 float price;
 
 void showDetails() {
	 
	 System.out.println("Brand: " + brand);
	 System.out.println("Price: " + price);

	 if(price > 20000) {
		 System.out.println("Expensive phone");
	 }
	 else
	 {
		 System.out.println("Budget phone");
	 }
 }
 
 public static void main(String[] args) {
	 Mobile m1 = new Mobile();
	 m1.brand = "OPPO A55";
	 m1.price = 15000;
	 m1.showDetails();
	 
	 Mobile m2 = new Mobile();
	 m2.brand = "Realme";
	 m2.price = 21000;
	 m2.showDetails();
 }
}
