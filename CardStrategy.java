class CardStrategy implements paymentStrategy
{
    @Override
    public boolean validate(String req)
    {
        if (req == null) {
            return false;
        }
        // Remove spaces or dashes if the user entered them
        String cardNumber = req.replaceAll("\\D", "");

        // Standard card numbers are between 13 and 19 digits
        if (cardNumber.length() < 13 || cardNumber.length() > 19) {
            return false;
        }
        int sum = 0;
        boolean shouldDouble = false;
        // Loop backwards from the rightmost digit
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = cardNumber.charAt(i) - '0';

            if (shouldDouble) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9; // Same as adding the two digits together (e.g., 16 -> 1+6 = 7)
                }
            }
            sum += digit;
            shouldDouble = !shouldDouble; // Flip the flag for every alternate digit
        }
        // Valid if the total sum is a multiple of 10
        return (sum % 10 == 0);
    }
    @Override
    public void pay(double amt,String req)
    {
    	System.out.println("card Transaction is Successful");
    }
}
