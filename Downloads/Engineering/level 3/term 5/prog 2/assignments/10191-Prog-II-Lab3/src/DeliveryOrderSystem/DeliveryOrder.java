/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DeliveryOrderSystem;
import DigitalWallet.*;

/**
 *
 * @author shery
 */
public class DeliveryOrder {
    private String orderId;
    private String customerName;
    private String deliveryAddress;
    private int itemCount;
    private double subtotal;
    private boolean isPaid;
    private boolean isDelivered;
    private String paymentMethod; //can be cash or wallet
    private DigitalWallet wallet; //null when not using wallet to pay
    private static final String CASH = "CASH";
    private static final String WALLET = "WALLET";
    
    //cash order constructor:
    public DeliveryOrder(String orderId,String customerName,String deliveryAddress,
                        int itemCount,double subtotal) {
        if(!isValidString(customerName) || !isValidString(deliveryAddress) || !isValidString(orderId) || itemCount<=0){
            //we use exception as invalid data should not create invalid state
            throw new IllegalArgumentException("Invalid information");
        }
        this.orderId = orderId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.itemCount = itemCount;
        if(subtotal<0)
            subtotal = 0;
        this.subtotal = subtotal;
        this.paymentMethod = CASH;
        //by default, wallet will be null and delivery and payment status will be false
    }
    //wallet order constructor:
    public DeliveryOrder(String orderId,String customerName,String deliveryAddress, 
                        int itemCount,double subtotal,DigitalWallet wallet){
        if(!isValidString(customerName) || !isValidString(deliveryAddress) || !isValidString(orderId)){
            //we use exception as invalid data should not create invalid state
            throw new IllegalArgumentException("Invalid information");
        }
        this.orderId = orderId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        if(itemCount<0){
            itemCount = 0;
        }
        this.itemCount = itemCount;
        if(subtotal<0){
            subtotal = 0;
        }
        this.subtotal = subtotal;
        if(wallet==null){
            //since wallet is null, payment is switched to cash. user is alerted.
            paymentMethod = CASH;
            System.out.println("Warning: no wallet was provided, so payment method is set to cash");
        }
        else{
            this.wallet = wallet;
            paymentMethod = WALLET;
        }
        //by default, delivery and payment status will be false
    }
    public String getOrderId(){
        return orderId;
    }
    public String getCustomerName(){
        return customerName;
    }
    public void setCustomerName(String newName){
        if(isValidString(newName) && !isDelivered){
            customerName = newName;
        }
    }
    public String getDeliveryAddress(){
        return deliveryAddress;
    }
    public void setDeliveryAddress(String newAddress){
        if(isValidString(newAddress) && !isDelivered){
            deliveryAddress = newAddress;
        }
    }
    public int getItemCount(){
        return itemCount;
    }
    public void setItemCount(int newItemCount,double newSubtotal){
        //changing item count requires changing subtotal
        if(newItemCount>0 && newItemCount!=itemCount && !isDelivered && !isPaid){
            if(newSubtotal>=0){
                itemCount = newItemCount;
                subtotal = newSubtotal;
            }
        }
    }
    public double getSubtotal(){
        return subtotal;
    }
    public boolean getIsPaid(){
        return isPaid;
    }
    public boolean getIsDelivered(){
        return isDelivered;
    }
    public String getPaymentMethod(){
        return paymentMethod;
    }
    public boolean changeToCashPayment(){
        //return true if changed successfully
        if(!isPaid && !paymentMethod.equals(CASH) && !isDelivered){
            wallet = null;
            paymentMethod = CASH;
            return true;
        }
        return false;
    }
    public boolean changeToWalletPayment(DigitalWallet wallet){
        //return true if changed successfully;
        if(!isPaid && !paymentMethod.equals(WALLET) && wallet!=null && !isDelivered){
            this.wallet = wallet;
            paymentMethod = WALLET;
            return true;
        }
        return false;
    }
    public boolean changeWallet(DigitalWallet newWallet){
        //return true if walled changed succesfully
        if(newWallet!=null && !isPaid && !isDelivered && paymentMethod.equals(WALLET)){
            wallet = newWallet;
            return true;
        }
        return false;
    }
    private boolean isValidString(String text){
        return(text!=null && !text.isBlank());
    }
    private double calculateDeliveryCost(){
        if(subtotal<500){
            return 50;
        }
        if(subtotal<1000){
            return 30;
        }
        return 10;
    }
    public double calculateTotalOrderCost(){
        return (subtotal + calculateDeliveryCost());
    }
    public boolean payForOrder(){
        //return true if payment successful
        //if customer uses cash
        if(paymentMethod.equals(CASH) && !isPaid){
            isPaid = true;
            return true;
        }
        //if customer uses wallet
        else if(paymentMethod.equals(WALLET) && !isPaid){
            boolean withdrawSuccess = wallet.withdraw(calculateTotalOrderCost());
            if(withdrawSuccess){
                isPaid = true;
                return true;
            }           
        }
        return false;
    }
    public boolean deliverOrder(){
        if(isPaid && !isDelivered){
            isDelivered = true;
            return true;
        }
        return false;
    }
    public void printOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Address: " + deliveryAddress);
        System.out.println("Item Count: " + itemCount);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Total Cost: " + calculateTotalOrderCost());
        System.out.println("Is Paid: " + isPaid);
        System.out.println("Is Delivered: " + isDelivered);
        if (wallet != null) {
            System.out.println("Payment Method: Digital Wallet");
        } else {
            System.out.println("Payment Method: Cash");
        }   
    }
     //method to print delivery cost (for testing)
    public static void getDeliveryCost(String customerName, String address, double subtotal){
        DeliveryOrder order = new DeliveryOrder("cost_test",customerName,address,1,subtotal);
        double cost = order.calculateTotalOrderCost() - order.getSubtotal();
        System.out.printf("Delivery cost for $%.2f: $%.2f\n",subtotal,cost);
    }
}
