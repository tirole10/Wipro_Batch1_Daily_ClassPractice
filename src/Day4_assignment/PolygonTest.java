package Day4_assignment;

//Interface
interface Polygon {

 // abstract method
 double getArea();

 // default method
 default double getPerimeter(int... sides) {
     int sum = 0;
     for(int side : sides) {
         sum += side;
     }
     return sum;
 }

 // static method
 static String shapeInfo() {
     return "Polygons are 2D shapes with multiple sides.";
 }
}

//Rectangle class
class Rectangle implements Polygon {
 int length, width;

 Rectangle(int length, int width) {
     this.length = length;
     this.width = width;
 }

 public double getArea() {
     return length * width;
 }
}

//Triangle class
class Triangle implements Polygon {
 int base, height;

 Triangle(int base, int height) {
     this.base = base;
     this.height = height;
 }

 public double getArea() {
     return 0.5 * base * height;
 }
}

//Main class
public class PolygonTest {
 public static void main(String[] args) {

     // Rectangle object
     Rectangle r = new Rectangle(10, 5);
     System.out.println("Rectangle Area: " + r.getArea());
     System.out.println("Rectangle Perimeter: " + r.getPerimeter(10, 5, 10, 5));

     // Triangle object
     Triangle t = new Triangle(6, 4);
     System.out.println("\nTriangle Area: " + t.getArea());
     System.out.println("Triangle Perimeter: " + t.getPerimeter(3, 4, 5));

     // Static method call
     System.out.println("\n" + Polygon.shapeInfo());
 }
}