public class CreditCardInformation {

    private int Cvv;
    private int expirationYear;
    private int expirationMonth;
    private String creditCardNumber;
    private String nameOnCard;
    private CardType cardType;
    private boolean isVerified;

    public void creditCardVerify(int Cvv, int expirationYear, int expirationMonth, String creditCardNumber, String nameOnCard, CardType cardType){
       if(Cvv < 0 || Cvv > 999){
           throw new IllegalArgumentException("Invalid-Cvv");
       }
       this.Cvv = Cvv;

       if(expirationYear < 2026){
           throw new IllegalArgumentException("Invalid-Year Input");
       }
        this.expirationYear = expirationYear;

       if(expirationMonth < 1 || expirationMonth > 12) {
           throw new IllegalArgumentException("Invalid-expirationMonth");
       }
       this.expirationMonth = expirationMonth;

       if(creditCardNumber.length() < 15 || creditCardNumber.length() > 16){
           throw new IllegalArgumentException("Invalid- Credit-Card-Number");
       }
       this.creditCardNumber = creditCardNumber;
       this.nameOnCard = nameOnCard;
       this.cardType = cardType;
       this.isVerified = true;
    }

    public boolean isVerified(){
        return isVerified;
    }

}
