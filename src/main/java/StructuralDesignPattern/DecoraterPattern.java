package StructuralDesignPattern;

interface Pizza{
	String getDescription();
	int getCost();
}

class PlainPizza implements Pizza{
	
	@Override
	public String getDescription() {
		return "Plain Pizza";
	}
	
	@Override
	public int getCost() {
		return 150;
	}
}

class MargheritaPizza implements Pizza{
	
	@Override
	public String getDescription() {
		return "Margherita Pizza";
	}
	
	@Override
	public int getCost() {
		return 200;
	}
}

abstract class PizzaDecorator implements Pizza{
	Pizza pizza;
	
	public PizzaDecorator(Pizza pizza) {
		this.pizza=pizza;
	}
}

class ExtraCheese extends PizzaDecorator{
	
	public ExtraCheese(Pizza pizza) {
		super(pizza);
	}
	
	@Override
	public String getDescription() {
		return pizza.getDescription() + " , ExtraCheese";
 	}
	
	@Override
	public int getCost() {
		return pizza.getCost() + 40;
	}
	
}

class Olives extends PizzaDecorator {
    public Olives(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Olives";
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 30;
    }
}

// =========== Concrete Decorator: Adds Stuffed Crust Cheese ==============
class StuffedCrust extends PizzaDecorator {
    public StuffedCrust(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Stuffed Crust";
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 50;
    }
}

public class DecoraterPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Pizza pizza=new PlainPizza();
		pizza=new Olives(pizza);
		pizza=new StuffedCrust(pizza);
		System.out.println(pizza.getCost());
		System.out.println(pizza.getDescription());
		
	}

}
