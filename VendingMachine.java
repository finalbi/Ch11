public class VendingMachine {
	private String item;
	private int amount;
	private int cost;
	private int credit;
	private static int totalSold;
	public VendingMachine(String item, int amount, int cost) {
		this.item = item;
		this.amount = amount;
		this.cost = cost;
	}
	
	public int purchase() {
		if (credit < cost || isSoldOut()) return -1;
		int preCredit = credit - cost;
		amount--;
		totalSold++;
		credit = 0;
		return preCredit;
	}
	public int cancel() {
		int preCredit = credit;
		credit = 0;
		return preCredit;
	}
	public boolean insert(int amount) {
		 if (isSoldOut()) return false;
		 credit += amount;
		 return true;
	}
	public boolean isSoldOut() { return amount == 0;}
	public int getCredit() { return credit;}
	public static int getTotalSold() { return totalSold;}
	
	
	public String toString() { return item + ": " + amount + " left @ " + cost + "c, credit " + credit + "c";}
}
