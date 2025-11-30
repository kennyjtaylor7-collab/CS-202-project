
public class Amphibian extends Animal {
private String species;
private Enclosure enclosureOfAnim;

	
	public Amphibian(String name, int num, String food, String species) {
	super(name, num, food);
	this.species = species;
	}
	
	public void setEnclosure(Enclosure enclosure) {
		this.enclosureOfAnim = enclosure;
	}
	
	
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Animal Enclosure: " + enclosureOfAnim.getName());
		System.out.println("Animal Species: " + species);
		
	}
	
}
