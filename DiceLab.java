public class DiceLab {
	
	public static void main(String[] args) {
		B1b();
	}
	
	// count: 181, percentage 18%
	public static void B1a() {
		Die d1 = new Die(6);
		Die d2 = new Die(6);
		int count = 0;
		for(int i = 1;i <= 1000;i++) count = d1.roll() + d2.roll() == 7 ? count + 1 : count;
		System.out.println("count: " + count);
		System.out.println("Percentage: " + count/10 + "%");
	}
	
	public static void B1b() {
		Die d1 = new Die(6);
		Die d2 = new Die(6);
		Die d3 = new Die(6);
		Die d4 = new Die(6);
		Die d5 = new Die(6);
		int count = 0;
		while (!(d1.matches(d2) && d2.matches(d3) && d3.matches(d4) && d4.matches(d5))) {
			count++;
			d1.roll();
			d2.roll();
			d3.roll();
			d4.roll();
			d5.roll();
		}
		System.out.println("count: " + count);
		System.out.println("value: " + d1.getValue());
	}
	// d20 count was constistantly higher; therfore it is more likely.
	public static void B1c() {
		Die d20 = new Die(20);
		Die d1 = new Die(6);
		Die d2 = new Die(6);
		int count6 = 0;
		for(int i = 1;i <= 10000;i++) count6 = d1.roll() + d2.roll() >= 9 ? count6 + 1 : count6;
		int count20 = 0;
		for(int i = 1;i <= 10000;i++) count20 = d20.roll() >= 15 ? count20 + 1 : count20;
		System.out.println("d20 count: " + count20);
		System.out.println("2d6 count: " + count6);
	}
}
