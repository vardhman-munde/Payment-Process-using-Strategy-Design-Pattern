class UpiStrategy implements paymentStrategy
{
    @Override
    public boolean validate(String req)
    {
        if (req == null || req.trim().isEmpty()) {
            return false;
        }

        // Standard UPI ID (VPA) regex pattern:
        // - Username: 3 to 50 alphanumeric characters, dots, hyphens, or underscores
        // - '@' symbol
        // - Bank handle: 2 to 20 lowercase/uppercase letters or digits
        String upiRegex = "^[a-zA-Z0-9.\\-_]{3,50}@[okhdfc,okyes,okybl]{2,10}$";

        return req.trim().matches(upiRegex);
    }
    @Override
    public void pay(double amt,String req)
    {
    	System.out.println("UPI Transaction Successfully done");
    }
}
