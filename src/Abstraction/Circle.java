package Abstraction;

 class Circle extends Shape {
    int radius = 3;
    void area() {
    double result = 3.14 *radius*radius;
    System.out.println("Circle: " +result);
    }

 public static void main(String[] args) {
	 Rectangle r = new Rectangle();
	 r.area();
	 
	 Circle c = new Circle();
	 c.area();
 }
}
