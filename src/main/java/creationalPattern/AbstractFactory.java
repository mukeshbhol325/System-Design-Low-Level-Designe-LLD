package creationalPattern;

interface PaymentGateway{
	void processPayment(double amount);
}

interface Invoice{
	void generateInvoice();
}

class RazorpayGateway implements PaymentGateway{
	public void processPayment(double amount) {
		System.out.println("Processing INR payment via Razorpay: " + amount);
	}
}

class PayUGateway implements PaymentGateway{
	public void processPayment(double amount) {
		System.out.println("Processing INR payment via PayU: " + amount);
	}
}

class GSTinvoice implements Invoice{
	public void generateInvoice() {
		System.out.println("Generating GST Invoice for India.");
	}
}

class PaypalGateway implements PaymentGateway{
	public void processPayment(double amount) {
		System.out.println("Processing dollar payment via Paypal: " + amount);
	}
}

class Stripe implements PaymentGateway{
	public void processPayment(double amount) {
		System.out.println("Processing dollar payment via Stripe: " + amount);
	}
}

class USinvoice implements Invoice{
	public void generateInvoice() {
		System.out.println("Generating US Invoice for USA.");
	}
}

interface RegionFactory{
	PaymentGateway createPaymentGateway(String gatewayType);
	Invoice generateInvoice();
}

class IndiaFactory implements RegionFactory{
	public PaymentGateway createPaymentGateway(String gatewayType) {
		if(gatewayType.equalsIgnoreCase("RazorpayGateway")) {
			return new RazorpayGateway();
		}else if(gatewayType.equalsIgnoreCase("PayUGateway")) {
			return new PayUGateway();
		}
		throw new IllegalArgumentException("Unsupported gateway for India: " + gatewayType);
	}
	
	public Invoice generateInvoice() {
		return new GSTinvoice();
	}
}

class USFactory implements RegionFactory{
	public PaymentGateway createPaymentGateway(String gatewayType) {
		if(gatewayType.equalsIgnoreCase("PaypalGateway")) {
			return new PaypalGateway();
		}else if(gatewayType.equalsIgnoreCase("Stripe")) {
			return new Stripe();
		}
		throw new IllegalArgumentException("Unsupported gateway for US: " + gatewayType);
	}
	
	public Invoice generateInvoice() {
		return new USinvoice();
	}
}

class CheckoutService{
	private PaymentGateway paymentGateway;
	private Invoice invoice;
	private String gatewayType;
	
	public CheckoutService(RegionFactory factory,String gatewayType) {
		this.gatewayType=gatewayType;
		this.paymentGateway=factory.createPaymentGateway(gatewayType);
		this.invoice=factory.generateInvoice();
	}
	public void completeOrder(double amount) {
		paymentGateway.processPayment(amount);
		invoice.generateInvoice();
	}
}





public class AbstractFactory {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CheckoutService IndiaCheckout=new CheckoutService(new IndiaFactory(),"RazorpayGateway");
		IndiaCheckout.completeOrder(1999.0);
	}

}
