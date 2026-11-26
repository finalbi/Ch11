public class Elevator {
	private int topFloor;
	private int floorsTravelled = 0;
	private int currentFloor = 1;
	
	public Elevator(int topFloor) {
		this.topFloor = topFloor;
	}
	public boolean goTo(int floor) {
		if (floor >= 1 && floor <= topFloor && floor != currentFloor) {
			floorsTravelled += Math.abs(currentFloor-floor);
			currentFloor = floor;
			return true;
		}
		return false;
	}
	public String toString() { return "Floor " + currentFloor + " of " + topFloor;}
 	public int getCurrentFloor() {return currentFloor;}
	public int getFloorsTravelled() {return floorsTravelled;}
}
