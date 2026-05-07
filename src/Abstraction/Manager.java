package Abstraction;

 class Manager extends Employee {
   
	 @Override
	 void calculateBonus() {
		 double bonus = salary * 0.2;
		 System.out.println("Manager bonus: " +bonus);
	 }
}
