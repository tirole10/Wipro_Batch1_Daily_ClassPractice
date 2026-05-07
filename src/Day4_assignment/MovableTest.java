package Day4_assignment;

//Interface
interface Movable {
 void moveUp();
 void moveDown();
 void moveLeft();
 void moveRight();
}

//Simple Point
class MovablePoint implements Movable {
 int x, y;

 MovablePoint(int x, int y) {
     this.x = x;
     this.y = y;
 }

 public void moveUp() { y++; }
 public void moveDown() { y--; }
 public void moveLeft() { x--; }
 public void moveRight() { x++; }

 public String toString() {
     return "(" + x + "," + y + ")";
 }
}

//Simple Circle
class MovableCircle implements Movable {
 MovablePoint center;
 int radius;

 MovableCircle(int x, int y, int radius) {
     center = new MovablePoint(x, y);
     this.radius = radius;
 }

 public void moveUp() { center.moveUp(); }
 public void moveDown() { center.moveDown(); }
 public void moveLeft() { center.moveLeft(); }
 public void moveRight() { center.moveRight(); }

 public String toString() {
     return "Circle Center: " + center + " Radius: " + radius;
 }
}

//Simple Rectangle
class MovableRectangle implements Movable {
 MovablePoint p1, p2;

 MovableRectangle(int x1, int y1, int x2, int y2) {
     p1 = new MovablePoint(x1, y1);
     p2 = new MovablePoint(x2, y2);
 }

 public void moveUp() {
     p1.moveUp();
     p2.moveUp();
 }

 public void moveDown() {
     p1.moveDown();
     p2.moveDown();
 }

 public void moveLeft() {
     p1.moveLeft();
     p2.moveLeft();
 }

 public void moveRight() {
     p1.moveRight();
     p2.moveRight();
 }

 public String toString() {
     return "Rectangle: " + p1 + " to " + p2;
 }
}

//Main Class
public class MovableTest {
 public static void main(String[] args) {

     MovablePoint p = new MovablePoint(1, 1);
     System.out.println("Point: " + p);
     p.moveUp();
     System.out.println("After move: " + p);

     MovableCircle c = new MovableCircle(2, 2, 5);
     System.out.println(c);
     c.moveRight();
     System.out.println("After move: " + c);

     MovableRectangle r = new MovableRectangle(0, 0, 3, 3);
     System.out.println(r);
     r.moveUp();
     System.out.println("After move: " + r);
 }
}
