public // Abstract class
abstract class Animal {
  // Abstract method (does not have a body)
  public abstract void animalSound();
  // Regular method
  public void sleep() {
    System.out.println("Zzz");
  }
}

// Sub class (inherit from Animal)
class Pig extends Animal {
  public void animalSound() {
    // The body  of animalSound() is provided here
    System.out.println("The p.  ig says: wee wee");
System.out.println("The p.  ig says: wee wee");
