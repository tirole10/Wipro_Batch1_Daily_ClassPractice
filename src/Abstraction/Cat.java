package Abstraction;

class Cat extends Animal {
   void sound() {
	   System.out.println("Cat meows");
   }
   
   public static void main(String[] args) {
	   Dog d = new Dog();
	   d.sound();
	   
	   Cat c = new Cat();
	   c.sound();
   }
}
