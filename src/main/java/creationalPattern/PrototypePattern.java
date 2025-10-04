package creationalPattern;

import java.util.HashMap;
import java.util.Map;

interface EmailTemplate extends Cloneable{
	EmailTemplate clone();
	void setContent(String content);
	void send(String To);
}

class WelcomeEmail implements EmailTemplate{
	String subject;
	String content;
	public WelcomeEmail() {
		this.subject="Welcome to TUF+";
		this.content="Hi There! Thanks for joining us";
	}
	@Override
	public WelcomeEmail clone() {
		try {
            return (WelcomeEmail) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
	}
	@Override
	public void setContent(String content) {
		this.content=content;
	}
	public void send(String to) {
		System.out.println("Sending to " + to + ": [" + subject + "] " + content);
	}
}

class EmailTempleteRegistery{
	private static final Map<String,EmailTemplate> templetes=new HashMap<> ();
	
	static {
		templetes.put("Welcome", new WelcomeEmail());
        // templates.put("discount", new DiscountEmail());
        // templates.put("feature-update", new FeatureUpdateEmail())
	}
	
	public static EmailTemplate getTemplete(String type) {
		return templetes.get(type).clone();
	}
}



public class PrototypePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EmailTemplate welcomeemail1=EmailTempleteRegistery.getTemplete("Welcome");
		welcomeemail1.setContent("Hi Alice, welcome to TUF Premium!");
		welcomeemail1.send("alice@example.com");

        EmailTemplate welcomeEmail2 = EmailTempleteRegistery.getTemplete("Welcome");
        welcomeEmail2.setContent("Hi Bob, thanks for joining!");
        welcomeEmail2.send("bob@example.com");
		
	}

}
