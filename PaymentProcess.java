import java.util.Scanner;
public class PaymentProcess
{
	static private paymentStrategy strategy;
	static public void setStrategy(paymentStrategy strategys)
	{
	 strategy= strategys;
	}
	static protected void verifyAndTransfer(double amt,String req)
	{
		if(!strategy.validate(req))
		{
			System.out.println("Validation Failed");
			return;
		}
		strategy.pay(amt,req); 
	}
	static private Double amt;
	static private String req;
	static void getCardDetails()
	{
	    	Scanner sc = new Scanner(System.in);
	    	System.out.println("Enter Details :");
			System.out.println("Amount");
			amt=sc.nextDouble();
			System.out.print("Card Number:");
			req=sc.next();
			verifyAndTransfer(amt,req);
	}
	static void getUpiDetails()
	{
			Scanner sc = new Scanner(System.in);
	    	System.out.println("Enter Details :");
			System.out.println("Amount");
			amt=sc.nextDouble();
			System.out.print("UPI ID:");
			req=sc.next();
			verifyAndTransfer(amt,req);
	}
	static public void getStrategy()
	    { 
	    	Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Payment Gateway:1)CardStrategy 2)UpiStrategy  :");
			String type1=sc.nextLine();
			if(type1.equalsIgnoreCase("CardStrategy"))
			{ 
				setStrategy(new CardStrategy());
				getCardDetails();
			}
			else if (type1.equalsIgnoreCase("UpiStrategy")) 
			{	
				setStrategy(new UpiStrategy());
				getUpiDetails();
		    }
		    else
		    {
		    	return;
		    }
		}
}