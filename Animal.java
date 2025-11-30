
public class Animal {

	private String name;
	private int num;
	private String food;

	
	
	public Animal(String name, int num, String food) {
		this.name = name;
		this.num = num;
		this.food = food;
		
		}
	

	
	public void displayDetails() {
		
		System.out.print("\n");
		System.out.println("Showing details for " + name);
		System.out.println("How many in Zoo: " + num);
		System.out.println("Animal Diet: " + food);
	}
	
	}

