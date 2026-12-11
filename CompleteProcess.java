import java.util.Scanner;
public class CompleteProcess
{
	static PaymentProcess pp;
	static Double amt;
	static String req;
	static void getCardDetails()
	{
	    	Scanner sc = new Scanner(System.in);
	    	System.out.println("Enter Details :");
			System.out.println("Amount");
			amt=sc.nextDouble();
			System.out.print("Card Number:");
			req=sc.next();
	}
	static void getUpiDetails()
	{
			Scanner sc = new Scanner(System.in);
	    	System.out.println("Enter Details :");
			System.out.println("Amount");
			amt=sc.nextDouble();
			System.out.print("UPI ID:");
			req=sc.next();
	}
	static public void getStrategy()
	    {   pp=new PaymentProcess();
	    	Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Payment Gateway:1)CardStrategy 2)UpiStrategy  :");
			String type1=sc.nextLine();
			if(type1.equalsIgnoreCase("CardStrategy"))
			{ pp=new PaymentProcess();
				pp.setStrategy(new CardStrategy());
				getCardDetails();
				pp.verifyAndTransfer(amt,req);
			}
			else if (type1.equalsIgnoreCase("UpiStrategy")) 
			{	
				pp.setStrategy(new UpiStrategy());
				getUpiDetails();
				pp.verifyAndTransfer(amt,req);
		    }
		    else
		    {
		    	return;
		    }
	    }
	public static void main(String[] args) {
	   pp=new PaymentProcess();
		Scanner sc = new Scanner(System.in);
		getStrategy();
	}
}	