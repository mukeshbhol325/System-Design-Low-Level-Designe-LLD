package StructuralDesignPattern;

interface PaymentGateway{
	public void pay(String orderId,int amount);
}

class PayUGateway implements PaymentGateway{
	
	@Override
	public void pay(String orderId,int amount) {
		System.out.println("Paid Rs." + amount + " using PayU for order: " + orderId);
	}
}

class RazerPay{
	public void MakePayment(String orderId,int amount) {
		System.out.println("Paid Rs." + amount + " using RazerPay for order: " + orderId);
	}
}

class RazerPayadapter implements PaymentGateway{
	private RazerPay rp;
	public RazerPayadapter() {
		this.rp=new RazerPay();
	}
	
	@Override
	public void pay(String orderId,int amount) {
		rp.MakePayment(orderId, amount);
	}
	
}

class checkoutService{
	private PaymentGateway paymentgateway;
	
	public checkoutService(PaymentGateway paymentgateway) {
		this.paymentgateway=paymentgateway;
	}
	
	public void checkout(String orderId,int amount) {
		paymentgateway.pay(orderId, amount);
	}
	
}

public class AdapterPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		checkoutService checkoutservice=new checkoutService(new RazerPayadapter());
		checkoutservice.checkout("24",2244);
		
		
	}

}
