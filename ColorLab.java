//B3b
/*
 * rgb(200, 100, 255)
 * false
 * true 
 * rgb(250, 150, 255)
 * rgb(225, 125, 255)
 * #E17DFF
 * true 
*/
/*
 * c2 changes c1 because c2 is a refrence to c1.
 * c1 == c3 prints false, because c1 and c3 do not refrence the same varible. c1.equals(c3) returns true, because c1 and c3 fufill the conditions for the .equals method that is set in the RGBColor class.
 * The hexcode on the final line is not the inverse due to the faxct that inverse does not alter the current color and instead returns a new RGBColor that has the inverse values.
 */ 
public class ColorLab {
	public static void main(String[] args) {
		gradient();
	}
	//B3a
	public static void gradient() {
		System.out.println(new RGBColor(255,0,0).toHex());
		System.out.println(new RGBColor(204,0,51).toHex());
		System.out.println(new RGBColor(153,0,102).toHex());
		System.out.println(new RGBColor(102,0,153).toHex());
		System.out.println(new RGBColor(51,0,204).toHex());
		System.out.println(new RGBColor(0,0,255).toHex());
	}
	//B3c
	public static RGBColor darkest(RGBColor a, RGBColor b,RGBColor c){
		RGBColor min = a;
		if (b.brightness() < min.brightness()) min = b;
		if (c.brightness() < min.brightness()) min = c;
		
		return min;
	}
}
