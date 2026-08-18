package practiceExamwork;

public class CruiseControl {
	private static int cruiseSpeed = -1;
	private static boolean on = false;
	
	public static void Set(int newSpeed) {
		if(!on)
			return;
		
		if(Car.GetSpeed() > newSpeed)
			Car.DecreaseSpeed(newSpeed);
		else if(Car.GetSpeed() < newSpeed)
			Car.IncreaseSpeed(newSpeed);
		cruiseSpeed = newSpeed;
	}
	public static void Resume() {
		if(!on)
			return;
		if(cruiseSpeed == -1)
			throw new RuntimeException("cannot call Resume when car has never been turned on before");
		Set(cruiseSpeed);
		
	}
	public static void Toggle() {
		on = !on;
	}
}
