package Abstraction;

 class Rectangle  extends Shape {
	 
	 int length = 10;
	 int breadth = 5;
     void area() {
    	 int result = length * breadth;
    	 System.out.println("Rectangle area is: " +result);
     }
}
