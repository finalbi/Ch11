public class Hero {
	
	private static int count;
	private int maxHp, power,hp;
	private String name;
	
	public Hero(String name, int maxHp, int power) {
		this.name = name;
		this.power = power;
		this.maxHp = maxHp;
		this.hp = maxHp;
		count++;
	}
	public void takeDamage(int amount) {hp = hp - amount >= 0 ? hp - amount : 0;}
	public void heal(int amount) {
		if (!isDefeated()) {
		   hp = hp + amount  > maxHp ? maxHp : hp + amount;
		}
	}
	public boolean attack(Hero target) {
		if (target == this || target.isDefeated() || isDefeated()) return false;
		target.takeDamage(power);
		return true;
	}
	public String toString() { 
		if (!isDefeated()) return name + " [HP " + hp + "/" +  maxHp + "]";
		return name + "[DEFEATED]"; 
	}
	public boolean isDefeated() {return hp == 0;}
	public String getName() {return name;}
	public int getPower() {return power;}
	public int getMaxHP() {return maxHp;}
	public static int getHeroCount() {return count;}
}
