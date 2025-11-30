import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {

		 
		Enclosure Savanna = new Enclosure("Savanna", 50);
		Enclosure Forest = new Enclosure("Forest", 20);
		Enclosure TemperateCoastal = new Enclosure("Temperate Coastal", 50);
		Enclosure TropicalAviary = new Enclosure("Tropical Aviary", 40);
		Enclosure Aviary = new Enclosure("Aviary", 30);
		Enclosure Australian = new Enclosure("Australian", 10);
		Enclosure Swamp = new Enclosure("Swamp", 12);
		Enclosure Wetlands = new Enclosure("Wetlands", 12);
		Enclosure Indonesian = new Enclosure("Indonesian", 6);
		Enclosure Rainforest = new Enclosure("Rainforest", 30);
		Enclosure AmphibianHouse = new Enclosure("Amphibian House", 120);
		Enclosure Freshwater = new Enclosure("Freshwater", 20);
		Enclosure SharkAquariam = new Enclosure("Shark Aquarium", 20);
		Enclosure Lagoon = new Enclosure("Lagoon", 30);
		Enclosure CoralReef = new Enclosure("Coral Reef", 50);
		Enclosure AmazonReef = new Enclosure("Amazon Reef", 40);
		Enclosure TropicalFreshwater = new Enclosure("Tropical Freshwater", 50);
		Enclosure ButterflyGarden = new Enclosure("Butterfly Garden", 300);
		Enclosure MothPavillion = new Enclosure("Moth Pavillion", 200);
		Enclosure Insectarium = new Enclosure("Insectarium", 900);
		Enclosure PollinatorGarden = new Enclosure("Pollinator Garden", 15000);


		Mammal Lion = new Mammal("Lion", 7, "Beef, Horse Meat", "Mammal");
		Lion.setEnclosure(Savanna);
		
		Mammal Tiger = new Mammal("Tiger", 4, "Beef, Horse Meat, Rabbit Meat", "Mammal");
		Tiger.setEnclosure(Forest);
		
		Mammal Elephant = new Mammal("Elephant", 4, "Hay, Fruits, Vegetables", "Mammal");
		Elephant.setEnclosure(Savanna);
		
		Mammal Giraffe = new Mammal("Giraffe", 6, "Leaves, Twins, Hay", "Mammal");
		Giraffe.setEnclosure(Savanna);
		
		Mammal Zebra = new Mammal("Zebra", 8, "Hay", "Mammal");
		Zebra.setEnclosure(Savanna);
		
		Bird Penguin = new Bird("Penguin", 30, "Fish, Squid", "Bird");
		Penguin.setEnclosure(TemperateCoastal);
		
		Bird Flamingo = new Bird("Flamingo", 25, "Flamingo Pellets, Shrimp, Crustaceans", "Bird");
		Flamingo.setEnclosure(TropicalAviary);
		
		Bird Peacock = new Bird("Peacock", 11, "Seeds, Grains, Fruits, Vegetables", "Bird");
		Peacock.setEnclosure(Aviary);
		
		Bird Ostrich = new Bird("Ostrich", 6, "Leafy Greens, Vegetables, Grains, Ostrich Pellets", "Bird");
		Ostrich.setEnclosure(Savanna);
		
		Bird Emu = new Bird("Emu", 5, "Leafy Greens, Vegetables, Grains", "Bird");
		Emu.setEnclosure(Australian);
		
		Reptile Crocodile = new Reptile("Crocodile", 5, "Fish, Rodents, Poultry, Raw Meat", "Reptile");
		Crocodile.setEnclosure(Swamp);
		
		Reptile Alligator = new Reptile("Alligator", 6, "Fish, Rodents, Raw Meat", "Reptile");
		Alligator.setEnclosure(Wetlands);
		
		Reptile KomodoDragon = new Reptile("Komodo Dragon", 3, "Beef, Chicken, Rodents, Rabbits", "Reptile");
		KomodoDragon.setEnclosure(Indonesian);
		
		Reptile Iguana = new Reptile("Iguana", 14, "Leafy Greens. Vegetables, Fruits", "Reptile");
		Iguana.setEnclosure(Rainforest);
		
		Reptile MonitorLizard = new Reptile("Monitor Lizard", 3, "Rodents. Chicks, Raw Meat", "Reptile");
		MonitorLizard.setEnclosure(Savanna);
		
		Amphibian Frog = new Amphibian("Frog", 30, "Crickets, Mealworms, Small Invertebrates", "Amphibian");
		Frog.setEnclosure(AmphibianHouse);
		
		Amphibian Toad = new Amphibian("Toad", 25, "Crickets, Mealworms, Earthworms Small Vertebrates", "Amphibian");
		Toad.setEnclosure(AmphibianHouse);
		
		Amphibian Salamander = new Amphibian("Salamander", 15, "Worms, Insects, Tiny Fish", "Amphibian");
		Salamander.setEnclosure(AmphibianHouse);
		
		Amphibian Newt = new Amphibian("Newt", 20, "Aquatic Insects, Worms, Small Crustaceans", "Amphibian");
		Newt.setEnclosure(AmphibianHouse);
		
		Amphibian Axolotl = new Amphibian("Axolotl", 10, "Worms, Small Fish, Aquatic Pellets", "Amphibian");
		Axolotl.setEnclosure(Freshwater);
		
		Fish Shark = new Fish("Shark", 8, "Mackerel, Herring, Squid", "Fish");
		Shark.setEnclosure(SharkAquariam);
		
		Fish Ray = new Fish("Ray", 15, "Fish, Squid, Shellfish", "Fish");
		Ray.setEnclosure(Lagoon);
		
		Fish Clownfish = new Fish("Clownfish", 36, "Brine Shrimp, Small Crustaceans", "Fish");
		Clownfish.setEnclosure(CoralReef);
		
		Fish Piranha = new Fish("Piranha", 20, "Fish Fillet, Shrimp, Carnivore Pellets", "Fish");
		Piranha.setEnclosure(AmazonReef);
		
		Fish Angelfish = new Fish("Angelfish", 25, "Flake Food, Brine Shrimp, Plant Matter", "Fish");
		Angelfish.setEnclosure(TropicalFreshwater);
		
		Insect Butterfly = new Insect("Butterfly", 160, "Nectar, Sugar Water, Fruit Slices", " Insect");
		Butterfly.setEnclosure(ButterflyGarden);
		
		Insect Moth = new Insect("Moth", 80, "Nectar, Fruit Juices, Honey Water", " Insect");
		Moth.setEnclosure(MothPavillion);
		
		Insect Ant = new Insect("Ant", 400, "Sugar Water, Honey, Fruits, Small Insects", " Insect");
		Ant.setEnclosure(Insectarium);
		
		Insect Bee = new Insect("Bee", 6000, "Nectar, Pollen", " Insect");
		Bee.setEnclosure(PollinatorGarden);
		
		Insect Wasp = new Insect("Wasp", 86, "Nectar, Fruit, Small Insects", " Insect");
		Wasp.setEnclosure(PollinatorGarden);
				
		
		String[][] species = {{"Lion", "Tiger", "Elephant", "Giraffe", "Zebra"},{"Penguin", "Flamingo", "Peacock", "Ostrich", "Emu"},
				{"Crocodile","Alligator", "Komodo Dragon", "Iguana", "Monitor Lizard"}, {"Frog", "Toad", "Salamander", "Newt", "Axolotl"},
				{"Shark", "Ray", "Clownfish", "Piranha", "Angelfish"}, {"Butterfly", "Moth", "Ant", "Bee", "Wasp"}}; 
		
		
				
		String[] food = {"Beef", "Horse Meat", "Rabbit Meat", "Hay", "Fruits", "Vegetables", "Leaves", "Twigs", "Fish", "Squid", "Flamingo Pellets",
				"Shrimp", "Crustaceans", "Seeds", "Grains", "Formulated Bird Pellets", "Leafy Greens", "Ostrich Pellets", "Emu Pellets",
				"Rodents", "Poultry", "Raw Meat", "Chicks", "Eggs", "Crickets", "Mealworms", "Small Invertebrates", "Earthworms",
				"Small Vertebrates", "Worms", "Insects", "Tiny Fish", "Aquatic Insects", "Small Crustaceans", "Aquatic Pellets", "Mackerel", 
				"Herring", "Shellfish", "Brine Shrimp", "Fish Fillet", "Carnivore Pellets", "Flake Food", "Plant Matter", "Nectar", "Sugar Water",
				"Fruit Slices", "Fruit Juices", "Honey Water", "Honey", "Pollen"};
				
	
		String[] foodAmount = {"500 lbs", "400 lbs", "150 lbs", "8000 lbs", "1200 lbs", "1500 lbs", "400 lbs", "300 lbs", "300 lbs", "100 lbs",
				"200 lbs", "100 lbs", "100 lbs", "150 lbs", "500 lbs", "300 lbs", "400 lbs", "200 lbs", "150 lbs", "1000 rodents", "400 lbs",
				"1000 lbs", "500 chicks", "50 eggs", "5000 crickets", "5000 mealworms", "1000 small invertebrates", "500 earthworms",
				"500 small vertebrates", "500 worms", "100000 insects", "500 tiny fish", "500 aquatic insects", "500 small crustaceans", "50 lbs",
				"200 lbs", "200 lbs", "100 lbs", "5 lbs", "100 lbs", "50 lbs", "50 lbs", "500 lbs", "50 lbs", "50 lbs", "100 lbs", "20 gallons",
				"20 lbs", "20 lbs", "5 lbs"};
		

		
		ArrayList<String> Animals = new ArrayList<String>();

		Animals.add("Alligator");
		Animals.add("Angelfish");
		Animals.add("Ant");
		Animals.add("Axolotl");
		Animals.add("Bee");
		Animals.add("Butterfly");
		Animals.add("Clownflish");
		Animals.add("Crocodile");
		Animals.add("Elephant");
		Animals.add("Emu");
		Animals.add("Flamingo");
		Animals.add("Frog");
		Animals.add("Giraffe");
		Animals.add("Iguana");
		Animals.add("Komodo Dragon");
		Animals.add("Lion");
		Animals.add("Monitor Lizard");
		Animals.add("Moth");
		Animals.add("Newt");
		Animals.add("Ostrich");
		Animals.add("Peacock");
		Animals.add("Penguin");
		Animals.add("Piranha");
		Animals.add("Ray");
		Animals.add("Salamander");
		Animals.add("Shark");
		Animals.add("Tiger");
		Animals.add("Toad");
		Animals.add("Wasp");
		Animals.add("Zebra");

		
		System.out.println("Welcome to the Zoo Management System!");
		
		int action;
		do {
		System.out.print("\n");
		System.out.println("The available actions are:");
		System.out.println("0 Stop using the Zoo Management System");
		System.out.println("1 See List of all animals");
		System.out.println("2 See an animal's data");
		System.out.println("3 See the amount of each food item");
		System.out.println("4 Group animals in zoo by species");
		System.out.print("What would you like to do? (Enter a number for the action):");
		
		Scanner keyboard = new Scanner(System.in);
			action = keyboard.nextInt();
		while (action < 0 || action > 4) {
			System.out.println("Invalid Input.");
			System.out.println("Enter a number between 0, 1, 2, 3, or 4:");
			action = keyboard.nextInt();
		}
			
		if (action == 1) {
			
			System.out.print("\n");
			System.out.println("Showing list of all animals:");
				for (int index = 0; index < Animals.size(); index++)
			System.out.println(index + 1 + ". " + Animals.get(index));
		} else if(action == 2) {
			
			System.out.print("Enter an animal name:");
			String waste = keyboard.nextLine();
			String animalName = keyboard.nextLine();
			String animalNameLower = animalName.toLowerCase();
			
			switch(animalNameLower) {
			case "lion" :
				Lion.displayDetails();
				break;
			case "tiger" :
				Tiger.displayDetails();
				break;
			case "elephant" :
				Elephant.displayDetails();
				break;
			case "giraffe" :
				Giraffe.displayDetails();
				break;
			case "zebra" :
				Zebra.displayDetails();
				break;
			case "penguin" :
				Penguin.displayDetails();
				break;
			case "flamingo" :
				Flamingo.displayDetails();
				break;
			case "peacock" :
				Peacock.displayDetails();
				break;
			case "ostrich" :
				Ostrich.displayDetails();
				break;
			case "emu" :
				Emu.displayDetails();
				break;
			case "crocodile" :
				Crocodile.displayDetails();
				break;
			case "alligator" :
				Alligator.displayDetails();
				break;
			case "komodo dragon" :
				KomodoDragon.displayDetails();
				break;
			case "iguana" :
				Iguana.displayDetails();
				break;
			case "monitor lizard" :
				MonitorLizard.displayDetails();
				break;
			case "frog" :
				Frog.displayDetails();
				break;
			case "toad" :
				Toad.displayDetails();
				break;
			case "salamander" :
				Salamander.displayDetails();
				break;
			case "newt" :
				Newt.displayDetails();
				break;
			case "axolotl" :
				Axolotl.displayDetails();
				break;
			case "shark" :
				Shark.displayDetails();
				break;
			case "ray" :
				Ray.displayDetails();
				break;
			case "clownfish" :
				Clownfish.displayDetails();
				break;
			case "piranha" :
				Piranha.displayDetails();
				break;
			case "angelfish" :
				Angelfish.displayDetails();
				break;
			case "butterfly" :
				Butterfly.displayDetails();
				break;
			case "moth" :
				Moth.displayDetails();
				break;
			case "ant" :
				Ant.displayDetails();
				break;
			case "bee" :
				Bee.displayDetails();
				break;
			case "wasp" :
				Wasp.displayDetails();
				break;
			
			}
		} else if(action == 3) {
			
			System.out.print("\n");
			System.out.println("Showing amount of each food item:");
				for (int i = 0; i < food.length ; i++) 
				{
				System.out.println((i + 1) + ". " + food[i] + " - " + foodAmount[i]);
				}

			
			
		}else if(action == 4) {
			
			System.out.print("\n");
			for (int i = 0; i < species.length; i++) {
				System.out.print(i + 1 + ". ");
				switch (i) {
				case 0 :
					System.out.print("Mammals: ");
					break;
				case 1 :
					System.out.print("Birds: ");
					break;
				case 2 : 
					System.out.print("Reptiles: ");
					break;
				case 3 :
					System.out.print("Amphibians: ");
					break;
				case 4 :
					System.out.print("Fish: ");
					break;
				case 5 :
					System.out.print("Insects: ");
					break;
					}
				
			for (int j = 0; j < species[0].length; j++) {
				System.out.print(species[i][j] + " ");
			}
			System.out.print("\n");
		}
			
		}

	
	} while (action != 0);
		System.out.println("Thanks for using the Zoo Management System!");
	}
}
