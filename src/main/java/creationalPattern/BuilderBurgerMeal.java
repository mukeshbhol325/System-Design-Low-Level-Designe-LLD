package creationalPattern;

import java.util.Arrays;
import java.util.List;

class BurgerMeal{
	
	private final String bunType;
	private final String patty;
	
	
	private final boolean hasCheese;
	private final List<String> topings;
	private final String side;
	private final String drink;
	
	private BurgerMeal(BurgerBuilder builder) {
		this.bunType=builder.bunType;
		this.patty=builder.patty;
		this.hasCheese=builder.hasCheese;
		this.topings=builder.topings;
		this.side=builder.side;
		this.drink=builder.drink;
		
		
		
	}
	//this is not required. just for understanding
	public void printAddons() {
		System.out.println(this.drink);
	}
	public static class BurgerBuilder{
		
		private final String bunType;
		private final String patty;
		
		
		private boolean hasCheese;
		private List<String> topings;
		private String side;
		private String drink;
		
		public BurgerBuilder(String bunType,String patty) {
			this.bunType=bunType;
			this.patty=patty;
		}
		
		public BurgerBuilder withCheese(boolean hasCheese) {
			this.hasCheese=hasCheese;
			return this;
		}
		public BurgerBuilder topings(List<String> topings) {
			this.topings=topings;
			return this;
		}
		
		public BurgerBuilder side(String side) {
			this.side=side;
			return this;
		}
		
		public BurgerBuilder drink(String drink) {
			this.drink=drink;
			return this;
		}
		
		public BurgerMeal build() {
			return new BurgerMeal(this);
		}
	}
	
}




public class BuilderBurgerMeal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BurgerMeal plainBurger=new BurgerMeal.BurgerBuilder("Wheat", "veg").build();
		List<String> topList= Arrays.asList("checken","Saucage");
		BurgerMeal topingsBurger=new BurgerMeal.BurgerBuilder("Wheat", "veg").topings(topList).drink("Coke").build();
		topingsBurger.printAddons();
		
	}
}
