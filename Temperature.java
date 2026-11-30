/*
 * it tells me that the field must be Celsius if it is converting
 * it wastes memory i chose C because it converts to Fahrenheit 
 */
public class Temperature {
	private double temp;
	
	public Temperature(double temp) {
		this.temp = temp;
	}
	public static Temperature fromFahrenheit(double f) {
		return new Temperature((f-32)/1.8);
	}
	public boolean warmerThan(Temperature a) { return temp > a.getCelsius();}
	public void warm(double a) { temp += a;}
	public String toString() {return String.format( "%.1f C", temp); }
	public boolean equals(Temperature a) { return temp == a.getCelsius();}
	public boolean isFreezing() { return temp <= 0;}
	public double getKelvin() { return temp +273.15;}
	public double getFahrenheit() { return temp*1.8 + 32;}
	public double getCelsius() { return temp;}
}
