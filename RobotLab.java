public class RobotLab {
/*B2a: Bolt  at (5,7) facing N
 *     Bolt  at (-5,7) facing W
 * 	   12
 *     17
*/

	public static void main(String[] args) {
		
		B2d();
	}
	
	public static void B2b() {
		Robot r = new Robot(":)",0,0);
		for (int i = 0;i < 4;i++) {
			r.forward(5);
			r.turnRight();
		}
		System.out.println(r);			
		System.out.println(r.getDistanceTravelled());
	}
	
	public static void moveTo(Robot r, int targetX, int targetY) {
		int diffX = r.getX() - targetX;
		int diffY = r.getY() - targetY;
		r.forward(-diffY);
		r.turnRight();
		r.forward(-diffX);
	}
	public static void B2d() {
		Robot check = new Robot("check",0,0);
		Robot r = new Robot(":)",0,0);
		int count = 0;
		while (r.distanceTo(check) <= 20) {
			if (count % 2 == 0) r.forward(count/2);
			else r.turnRight();
			count++;
		}
		System.out.println("Moves: " + count);
		System.out.println("Total Distance: " + r.getDistanceTravelled());
	}
}
