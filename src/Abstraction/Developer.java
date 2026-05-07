package Abstraction;

 class Developer extends Employee {
   @Override
   void calculateBonus() {
	   double bonus = salary * 0.1;
	   System.out.println("Developer Bonus: " +bonus);
   }
   
   public static void main(String[] args) {
	   Employee e;
	   e = new Manager();
	   e.salary = 100000;
	   e.calculateBonus();
	   
	   e = new Developer();
	   e.salary = 1000000;
	   e.calculateBonus();
   }
}