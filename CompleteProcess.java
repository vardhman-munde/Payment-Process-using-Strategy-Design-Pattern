import java.util.Scanner;
public class CompleteProcess
{
	static PaymentProcess pp;
	static public void getStrategy()
	    {   pp=new PaymentProcess();
	    	Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Payment Gateway:1)CardStrategy 2)UpiStrategy  :");
			String type1=sc.nextLine();
			if(type1.equalsIgnoreCase("CardStrategy"))
			{
				pp.setStrategy(new CardStrategy()); 
			}
			else{
				pp.setStrategy(new UpiStrategy());
		    }
	    }
	public static void main(String[] args) {
	   pp=new PaymentProcess();
		Scanner sc = new Scanner(System.in);
		getStrategy();
		System.out.println("Enter Details :");
		System.out.println("UPI ID/Card Number:");
		String req=sc.nextLine();
		System.out.println("Amount");
		Double amt=sc.nextDouble();
		pp.verifyAndTransfer(amt,req);
	}
}	