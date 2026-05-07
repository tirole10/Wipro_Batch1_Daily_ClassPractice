package Daily_Practise;

public class Car {

		// TODO Auto-generated method stub
		String Brand;
		float Speed;
		
		void drive() {
			System.out.println("Car is running");
			System.out.println(this.Brand);
			System.out.println(this.Speed);
		}



public static void main(String[] args) {
	Car C1 = new Car();
	C1.Brand = "BMW";
	C1.Speed = 120;
	
	C1.drive();
	
}
}