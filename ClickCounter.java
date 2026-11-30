public class ClickCounter {
	private int max;
	private int count;
	public ClickCounter(int max) {
		this.max = max;
	}
	public void click() {if (count < max) count++;}
	public void reset() {count = 0;}
	@Override
	public String toString() { return "Count: " + count + "/" + max;}
	public int getCount() {return count;}
	public boolean isFull() { return count == max;}
}
