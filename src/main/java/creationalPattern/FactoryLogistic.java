package creationalPattern;


interface  Logistics{
	void send();
}

class Road implements Logistics{
	@Override
	public void send() {
		System.out.println("Sending By road logic");
	}
}

class Air implements Logistics{
	@Override
	public void send() {
		System.out.println("Sending By Air");
	}
}
class FactoryLogistics {
	public static Logistics getLogistics(String mode) {
		if(mode.equalsIgnoreCase("Air")) {
			return new Air();
		}else if(mode.equalsIgnoreCase("Road")) {
			return new Road();
		}
		throw new IllegalArgumentException("Unknown logistics mode: " + mode);
	}
}
	
class LogisticsService{
	public void send(String path) {
		Logistics logistics=FactoryLogistics.getLogistics(path);
		logistics.send();
	}
}

	
class FactoryLogistic{	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LogisticsService service=new LogisticsService();
		service.send("Air");
		service.send("Road");
	}
}


