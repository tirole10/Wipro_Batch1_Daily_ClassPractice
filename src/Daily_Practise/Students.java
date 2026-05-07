package Daily_Practise;

public class Students {
  String name;
  int marks;
 
  void display() {
	  System.out.println("Name: " + name);
	  System.out.println("Marks: " +marks);
  }
  
  public static void main(String[] args) {
	  Students s1 = new Students();
	  s1.name = "Prachi";
	  s1.marks = 95;
	  
	  Students s2 = new Students();
	  s2.name = "Rahul";
	  s2.marks = 85;
	  
	  s1.display();
	  s2.display();
	  
  }
}
