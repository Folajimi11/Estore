import java.util.ArrayList;

public class BillingManager {
    private boolean customerExist;
    private ArrayList<BillingInformation> billingList = new ArrayList<>();

    public void addBillingInformation(BillingInformation billing) {
        billingList.add(billing);
    }

    public void displayBillingInformation(){
        for(BillingInformation billing : billingList){
            System.out.println(billing);
        }
    }

    public int getTotalCustomers() {
        return billingList.size();
    }

    public BillingInformation getUserBillingInformation(String receiverName){
        for(BillingInformation billing : billingList){
            if(billing.getReceiverName().equals(receiverName)){
                return billing;
            }
        }
        throw new IllegalArgumentException("Customer not found");
    }

    public boolean customerExist(String receiverName){
        for(BillingInformation billing : billingList){
            if(billing.getReceiverName().equals(receiverName)){
                return true;
            }
        }
        return false;
    }

}
