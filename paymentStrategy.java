interface paymentStrategy
{
    boolean validate(String req);
	void pay(double amt,String req);
}
