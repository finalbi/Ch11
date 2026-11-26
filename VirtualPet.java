public class VirtualPet {
	private String name;
	private int hunger = 5;
	private int happiness = 5;
	
	public VirtualPet(String name) {
		this.name = name;
	}
	public VirtualPet(String name, int hunger, int happiness) {
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}
	public void feed() {
		if (hunger - 3 < 0) hunger = 0;
		else hunger -= 3;
	}
	public void play() {
		if (happiness + 2 > 10) happiness = 10;
		else happiness += 2;
		if (hunger != 10)  hunger++;
	}
	public boolean isHappy() {
		return happiness >= 7 && hunger <= 4;
	}
	public String toString() {
		return name + " (hunger " + hunger + ", happiness " + happiness + ")"; 
	}
	public String getName() {return name;}
	public int getHunger() {return hunger;}
	public int getHappiness() {return happiness;}
	
}
