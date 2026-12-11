public class PaymentProcess
{
	 private paymentStrategy strategy;
	 public void setStrategy(paymentStrategy strategy)
	{
		this.strategy= strategy;
	}
	public void verifyAndTransfer(double amt,String req)
	{
		if(!strategy.validate(req))
		{
			System.out.println("Validation Failed");
			return;
		}
		strategy.pay(amt,req); 
	}
}