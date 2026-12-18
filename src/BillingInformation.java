public class BillingInformation {

    private String receiverPhoneNumber;
    private String receiverName;
    private String deliveryAddress;
    private String creditCard;

    public Object billingInformation(String receiverName, String receiverPhoneNumber, String deliveryAddress, String creditCard) {
        this.receiverName = receiverName;
        this.receiverPhoneNumber = receiverPhoneNumber;
        this.deliveryAddress = deliveryAddress;
        this.creditCard = creditCard;
        return null;
    }

    public String getReceiverName(){
        return receiverName;
    }

    public String getReceiverPhoneNumber() {
        return receiverPhoneNumber;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    @Override
    public String toString() {
        return "Name: " + receiverName + "Phone-Number" + receiverPhoneNumber + "Address: " + deliveryAddress;
    }

}
