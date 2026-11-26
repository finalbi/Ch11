public class Duration {
	private int hours,minutes,seconds;
	public Duration(int hours, int minutes, int seconds) {
		this.hours = hours;
		this.minutes = minutes;
		this.seconds = seconds;
		normalize();
	}
	
	public Duration(int totalSeconds) {
		seconds = totalSeconds;
		normalize();
	}
	public void increment(int secs) {
		seconds += secs;
		normalize();
	}
	private void normalize() {
		if (seconds >= 60) {
			minutes += seconds / 60;
			seconds %= 60;
		}
		if (minutes >= 60) {
				 hours = minutes /60;
				 minutes %= 60;
			} 
	}
	public Duration add(Duration d) {
		Duration dur = new Duration(d.hours+hours,d.minutes+minutes,d.seconds+seconds);
		return dur;
	}
	public boolean equals(Duration d) { return minutes ==d.minutes && hours == d.hours && seconds == d.seconds;}
	public String toString() {
		return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
	}
	private static String twoDigits(int n ) {
		return n >= 10 ? n + "" : "0" + n;  
	}
	public int getTotalSeconds() {return hours*3600 + minutes*60 + seconds;}
	public int getHours (){return hours;}
	public int getMinutes (){return minutes;}
	public int getSeconds (){return seconds;}
	

}
